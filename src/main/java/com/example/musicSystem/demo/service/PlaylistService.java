package com.example.musicSystem.demo.service;


import com.example.musicSystem.demo.entity.Playlist;
import com.example.musicSystem.demo.entity.Song;
import com.example.musicSystem.demo.entity.User;
import com.example.musicSystem.demo.repository.PlaylistRepository;
import com.example.musicSystem.demo.repository.SongRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistService {
    @Autowired private PlaylistRepository playlistRepo;
    @Autowired private SongRepository songRepo;

    public Playlist createPlaylist(String name, User owner) {
        Playlist p = new Playlist(name, owner);
        return playlistRepo.save(p);
    }

    public List<Playlist> getByOwner(User owner) { return playlistRepo.findByOwner(owner); }

    public Playlist addSongToPlaylist(Long playlistId, Long songId) {
        Playlist p = playlistRepo.findById(playlistId).orElseThrow(() -> new RuntimeException("Playlist not found"));
        Song s = songRepo.findById(songId).orElseThrow(() -> new RuntimeException("Song not found"));
        if (!p.getSongs().contains(s)) {
            p.getSongs().add(s);
            playlistRepo.save(p);
        }
        return p;
    }

    public Playlist removeSongFromPlaylist(Long playlistId, Long songId) {
        Playlist p = playlistRepo.findById(playlistId).orElseThrow(() -> new RuntimeException("Playlist not found"));
        Song s = songRepo.findById(songId).orElseThrow(() -> new RuntimeException("Song not found"));
        p.getSongs().removeIf(song -> song.getId().equals(songId));
        return playlistRepo.save(p);
    }

    public Optional<Playlist> findById(Long id) { return playlistRepo.findById(id); }
}

