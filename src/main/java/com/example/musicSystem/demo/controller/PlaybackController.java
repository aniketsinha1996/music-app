package com.example.musicSystem.demo.controller;


import com.example.musicSystem.demo.entity.Song;
import com.example.musicSystem.demo.entity.User;
import com.example.musicSystem.demo.service.AuthService;
import com.example.musicSystem.demo.service.PlaybackService;
import com.example.musicSystem.demo.service.SongService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/api/playback")
public class PlaybackController {
    @Autowired private PlaybackService playbackService;
    @Autowired private SongService songService;
    @Autowired private AuthService authService;

    @PostMapping("/play/{songId}")
    public PlaybackService.PlaybackInfo play(@RequestHeader("X-Auth-Token") String token, @PathVariable Long songId) {
        User u = authService.findByToken(token); if (u==null) throw new RuntimeException("Unauthorized");
        Song s = songService.findById(songId).orElseThrow(() -> new RuntimeException("Song not found"));
        return playbackService.play(u, s);
    }

    @PostMapping("/pause")
    public PlaybackService.PlaybackInfo pause(@RequestHeader("X-Auth-Token") String token) {
        User u = authService.findByToken(token); if (u==null) throw new RuntimeException("Unauthorized");
        return playbackService.pause(u);
    }

    @PostMapping("/resume")
    public PlaybackService.PlaybackInfo resume(@RequestHeader("X-Auth-Token") String token) {
        User u = authService.findByToken(token); if (u==null) throw new RuntimeException("Unauthorized");
        return playbackService.resume(u);
    }

    @PostMapping("/stop")
    public PlaybackService.PlaybackInfo stop(@RequestHeader("X-Auth-Token") String token) {
        User u = authService.findByToken(token); if (u==null) throw new RuntimeException("Unauthorized");
        return playbackService.stop(u);
    }

    @GetMapping("/current")
    public PlaybackService.PlaybackInfo current(@RequestHeader("X-Auth-Token") String token) {
        User u = authService.findByToken(token); if (u==null) throw new RuntimeException("Unauthorized");
        return playbackService.getCurrent(u);
    }
}

