public class level_1 {
    public static void playSong(MusicPlayer player, String artist, String title) {
        System.out.println("Success: " + player.play(artist, title));
    }

    public static void main(String[] args) {
        MusicPlayer legacy = new LegacyMusicPlayerAdapter(new LegacyMusicPlayer());
        MusicPlayer streaming = new StreamingPlayerAdapter(new StreamingPlayer());

        playSong(legacy, "Daft Punk", "One More Time");
        playSong(streaming, "Daft Punk", "One More Time");
    }
}

interface MusicPlayer {
    boolean play(String artist, String title);
}

class LegacyMusicPlayer {
    public int playTrack(String track) {
        if(track == null || track.trim().isEmpty()) {
            return 0;
        }

        System.out.println("[LEGACY PLAYER] " + track);
        return 1;
    }
}

class LegacyMusicPlayerAdapter implements MusicPlayer {
    private final LegacyMusicPlayer player;

    public LegacyMusicPlayerAdapter(LegacyMusicPlayer player) {
        this.player = player;
    }

    @Override
    public boolean play(String artist, String title) {
        return player.playTrack(artist + " - " + title) == 1;
    }
}

class Track {
    private final String artist;
    private final String title;

    public Track(String artist, String title) {
        this.artist = artist;
        this.title = title;
    }

    public String getArtist() { return artist; }
    public String getTitle() { return title; }
}

class StreamingPlayer {
    public boolean stream(Track track) {
        if(track == null) return false;
        System.out.println("[STREAMING PLAYER] " + track.getArtist() + " - " + track.getTitle());
        return true;
    }
}

class StreamingPlayerAdapter implements MusicPlayer {
    private final StreamingPlayer player;

    public StreamingPlayerAdapter(StreamingPlayer player) {
        this.player = player;
    }

    @Override
    public boolean play(String artist, String title) {
        return player.stream(new Track(artist, title));
    }
}
