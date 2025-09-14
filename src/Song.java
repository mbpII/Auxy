import java.time.LocalDate;

public class Song {
    private String artist;
    private String songName;
    private double songDuration;
    private LocalDate songRelease;

    public Song() {}

    public Song(String artist, String songName, double songDuration, LocalDate songRelease) {
        this.artist = artist;
        this.songName = songName;
        this.songDuration = songDuration;
        this.songRelease = songRelease;
    }

    public String getArtist() {
        return artist;
    }

    public String getSongName() {
        return songName;
    }

    public double getSongDuration() {
        return songDuration;
    }

    public LocalDate getSongRelease() {
        return songRelease;
    }
}
