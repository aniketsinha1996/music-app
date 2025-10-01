package com.example.musicSystem.demo.service;


import com.example.musicSystem.demo.entity.Song;
import com.example.musicSystem.demo.entity.User;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PlaybackService {
    public static class PlaybackInfo {
        public enum State { PLAYING, PAUSED, STOPPED }
        private Song currentSong;
        private State state;
        private long positionSeconds; // simulate position
        public PlaybackInfo(Song s){ this.currentSong = s; this.state = State.PLAYING; this.positionSeconds = 0; }
        public Song getCurrentSong(){ return currentSong; }
        public void setCurrentSong(Song s){ this.currentSong = s; }
        public State getState(){ return state; }
        public void setState(State st){ this.state = st; }
        public long getPositionSeconds(){ return positionSeconds; }
        public void setPositionSeconds(long p){ positionSeconds = p; }
    }

    // simple in-memory map userId -> playback info
    private Map<Long, PlaybackInfo> map = new ConcurrentHashMap<>();

    public PlaybackInfo play(User user, Song song) {
        PlaybackInfo info = new PlaybackInfo(song);
        map.put(user.getId(), info);
        return info;
    }

    public PlaybackInfo pause(User user) {
        PlaybackInfo info = map.get(user.getId());
        if (info==null) throw new RuntimeException("Nothing playing");
        info.setState(PlaybackInfo.State.PAUSED);
        return info;
    }

    public PlaybackInfo resume(User user) {
        PlaybackInfo info = map.get(user.getId());
        if (info==null) throw new RuntimeException("Nothing playing");
        if (info.getState() != PlaybackInfo.State.PAUSED) throw new RuntimeException("Not paused");
        info.setState(PlaybackInfo.State.PLAYING);
        return info;
    }

    public PlaybackInfo stop(User user) {
        PlaybackInfo info = map.get(user.getId());
        if (info==null) throw new RuntimeException("Nothing playing");
        info.setState(PlaybackInfo.State.STOPPED);
        map.remove(user.getId());
        return info;
    }

    public PlaybackInfo getCurrent(User user) {
        return map.get(user.getId());
    }
}

