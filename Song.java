
public class Song {

    private int songId;
    private String songName;
    private String artist;
    private String album;
    private String duration;

    // Constructor
    public Song(int songId, String songName,
                String artist, String album,
                String duration) {

        this.songId = songId;
        this.songName = songName;
        this.artist = artist;
        this.album = album;
        this.duration = duration;
    }

    // Getters
    public int getSongId() {
        return songId;
    }

    public String getSongName() {
        return songName;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public String getDuration() {
        return duration;
    }

    // Display song details
    public void displaySong() {

        System.out.println("Song ID: " + songId);
        System.out.println("Song Name: " + songName);
        System.out.println("Artist: " + artist);
        System.out.println("Album: " + album);
        System.out.println("Duration: " + duration);

        System.out.println("--------------------------");
    }
}
