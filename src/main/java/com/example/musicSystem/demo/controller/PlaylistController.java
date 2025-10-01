package com.example.musicSystem.demo.controller;


import com.example.musicSystem.demo.entity.Playlist;
import com.example.musicSystem.demo.entity.User;
import com.example.musicSystem.demo.service.AuthService;
import com.example.musicSystem.demo.service.PlaylistService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


import java.util.List;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {
    @Autowired private PlaylistService playlistService;
    @Autowired private AuthService authService;

    @PostMapping("/create")
    public Playlist create(@RequestHeader("X-Auth-Token") String token,
                           @RequestParam String name) {
        User u = authService.findByToken(token);
        if (u==null) throw new RuntimeException("Unauthorized");
        return playlistService.createPlaylist(name, u);
    }

    @GetMapping("/my")
    public List<Playlist> myPlaylists(@RequestHeader("X-Auth-Token") String token) {
        User u = authService.findByToken(token);
        if (u==null) throw new RuntimeException("Unauthorized");
        return playlistService.getByOwner(u);
    }

    @PostMapping("/{playlistId}/add/{songId}")
    public Playlist addSong(@RequestHeader("X-Auth-Token") String token,
                            @PathVariable Long playlistId,
                            @PathVariable Long songId) {
        User u = authService.findByToken(token);
        if (u==null) throw new RuntimeException("Unauthorized");
        Playlist p = playlistService.findById(playlistId).orElseThrow(() -> new RuntimeException("Not found"));
        if (!p.getOwner().getId().equals(u.getId())) throw new RuntimeException("Not your playlist");
        return playlistService.addSongToPlaylist(playlistId, songId);
    }

    @PostMapping("/{playlistId}/remove/{songId}")
    public Playlist removeSong(@RequestHeader("X-Auth-Token") String token,
                               @PathVariable Long playlistId,
                               @PathVariable Long songId) {
        User u = authService.findByToken(token);
        if (u==null) throw new RuntimeException("Unauthorized");
        Playlist p = playlistService.findById(playlistId).orElseThrow(() -> new RuntimeException("Not found"));
        if (!p.getOwner().getId().equals(u.getId())) throw new RuntimeException("Not your playlist");
        return playlistService.removeSongFromPlaylist(playlistId, songId);
    }
}
