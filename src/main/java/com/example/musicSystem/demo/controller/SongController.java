package com.example.musicSystem.demo.controller;


import com.example.musicSystem.demo.entity.Song;
import com.example.musicSystem.demo.entity.User;
import com.example.musicSystem.demo.service.AuthService;
import com.example.musicSystem.demo.service.SongService;
import com.example.musicSystem.demo.util.Role;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


import java.util.List;

@RestController
@RequestMapping("/api/songs")
public class SongController {
    @Autowired private SongService songService;
    @Autowired private AuthService authService;

    // Admin-only: add song
    @PostMapping("/add")
    public Song addSong(@RequestBody Song s, @RequestHeader("X-Auth-Token") String token) {
        User u = authService.findByToken(token);
        if (u==null) throw new RuntimeException("Unauthorized");
        if (u.getRole() != Role.ADMIN) throw new RuntimeException("Requires admin role");
        return songService.addSong(s);
    }

    @GetMapping("/list")
    public List<Song> list() { return songService.listAll(); }

    @GetMapping("/search")
    public List<Song> search(@RequestParam(value="title", required=false) String title,
                             @RequestParam(value="artist", required=false) String artist,
                             @RequestParam(value="genre", required=false) String genre) {
        if (title != null) return songService.searchByTitle(title);
        if (artist != null) return songService.searchByArtist(artist);
        if (genre != null) return songService.searchByGenre(genre);
        return songService.listAll();
    }
}

