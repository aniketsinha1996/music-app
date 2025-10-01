package com.example.musicSystem.demo.service;

import com.example.musicSystem.demo.entity.Song;
import com.example.musicSystem.demo.repository.SongRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;

@Service
public class SongService {
    @Autowired private SongRepository songRepo;

    public Song addSong(Song song) {
        return songRepo.save(song);
    }
    public List<Song> listAll() { return songRepo.findAll(); }
    public Optional<Song> findById(Long id) { return songRepo.findById(id); }

    public List<Song> searchByTitle(String title) { return songRepo.findByTitleContainingIgnoreCase(title); }
    public List<Song> searchByArtist(String artist) { return songRepo.findByArtistContainingIgnoreCase(artist); }
    public List<Song> searchByGenre(String genre) { return songRepo.findByGenreContainingIgnoreCase(genre); }
}

