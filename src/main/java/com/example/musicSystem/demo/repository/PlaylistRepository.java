package com.example.musicSystem.demo.repository;


import com.example.musicSystem.demo.entity.Playlist;
import com.example.musicSystem.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByOwner(User owner);
}

