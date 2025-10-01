package com.example.musicSystem.demo.entity;


import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "playlists")
public class Playlist {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    private User owner;

    @ManyToMany
    @JoinTable(name = "playlist_songs",
            joinColumns = @JoinColumn(name = "playlist_id"),
            inverseJoinColumns = @JoinColumn(name = "song_id"))
    private List<Song> songs = new ArrayList<>();

    public Playlist() {}
    public Playlist(String name, User owner) {
        this.name = name; this.owner = owner;
    }

    // getters / setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }
    public User getOwner(){ return owner; }
    public void setOwner(User owner){ this.owner = owner; }
    public List<Song> getSongs(){ return songs; }
    public void setSongs(List<Song> songs){ this.songs = songs; }
}

