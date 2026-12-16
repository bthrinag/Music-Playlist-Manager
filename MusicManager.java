
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class MusicManager {

    Scanner sc = new Scanner(System.in);

    // 1. Add Song
    public void addSong() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Song Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Artist Name: ");
            String artist = sc.nextLine();

            System.out.print("Enter Album Name: ");
            String album = sc.nextLine();

            System.out.print("Enter Duration: ");
            String duration = sc.nextLine();

            String query = "INSERT INTO songs(song_name, artist, album, duration) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, artist);
            ps.setString(3, album);
            ps.setString(4, duration);

            ps.executeUpdate();

            System.out.println("Song Added Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 2. View All Songs
    public void viewAllSongs() {

        ArrayList<Song> songs = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT * FROM songs";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                Song song = new Song(
                    rs.getInt("song_id"),
                    rs.getString("song_name"),
                    rs.getString("artist"),
                    rs.getString("album"),
                    rs.getString("duration")
                );

                songs.add(song);
            }

            if (songs.isEmpty()) {
                System.out.println("No Songs Found!");
            } else {
                for (Song song : songs) {
                    song.displaySong();
                }
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 3. Search Song
    public void searchSong() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Song Name to Search: ");
            String name = sc.nextLine();

            String query = "SELECT * FROM songs WHERE song_name LIKE ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                Song song = new Song(
                    rs.getInt("song_id"),
                    rs.getString("song_name"),
                    rs.getString("artist"),
                    rs.getString("album"),
                    rs.getString("duration")
                );

                song.displaySong();
                found = true;
            }

            if (!found) {
                System.out.println("Song Not Found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 4. Delete Song
    public void deleteSong() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Song ID to Delete: ");
            int id = Integer.parseInt(sc.nextLine());

            String query = "DELETE FROM songs WHERE song_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Song Deleted Successfully!");
            } else {
                System.out.println("Song ID Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 5. Create Playlist
    public void createPlaylist() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Playlist Name: ");
            String name = sc.nextLine();

            String query = "INSERT INTO playlists(playlist_name) VALUES(?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);

            ps.executeUpdate();

            System.out.println("Playlist Created Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 6. View All Playlists
    public void viewAllPlaylists() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT * FROM playlists";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            boolean found = false;

            while (rs.next()) {

                System.out.println("Playlist ID: " +
                    rs.getInt("playlist_id"));

                System.out.println("Playlist Name: " +
                    rs.getString("playlist_name"));

                System.out.println("--------------------------");

                found = true;
            }

            if (!found) {
                System.out.println("No Playlists Found!");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 7. Add Song to Playlist
    public void addSongToPlaylist() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Playlist ID: ");
            int playlistId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Song ID: ");
            int songId = Integer.parseInt(sc.nextLine());

            String query = "INSERT INTO playlist_songs(playlist_id, song_id) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, playlistId);
            ps.setInt(2, songId);

            ps.executeUpdate();

            System.out.println("Song Added to Playlist Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Unable to add song. Check the IDs or whether the song is already in the playlist.");
        }
    }

    // 8. View Songs in Playlist
    public void viewSongsInPlaylist() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Playlist ID: ");
            int playlistId = Integer.parseInt(sc.nextLine());

            String query =
                "SELECT p.playlist_name, s.song_id, s.song_name, " +
                "s.artist, s.album, s.duration " +
                "FROM playlists p " +
                "JOIN playlist_songs ps ON p.playlist_id = ps.playlist_id " +
                "JOIN songs s ON ps.song_id = s.song_id " +
                "WHERE p.playlist_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, playlistId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                if (!found) {
                    System.out.println("\nPlaylist Name: " +
                        rs.getString("playlist_name"));
                    System.out.println("===== SONGS =====");
                }

                Song song = new Song(
                    rs.getInt("song_id"),
                    rs.getString("song_name"),
                    rs.getString("artist"),
                    rs.getString("album"),
                    rs.getString("duration")
                );

                song.displaySong();
                found = true;
            }

            if (!found) {
                System.out.println("No songs found in this playlist. Check the playlist ID or add songs first.");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 9. Remove Song from Playlist
    public void removeSongFromPlaylist() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Playlist ID: ");
            int playlistId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Song ID to Remove: ");
            int songId = Integer.parseInt(sc.nextLine());

            String query =
                "DELETE FROM playlist_songs WHERE playlist_id = ? AND song_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, playlistId);
            ps.setInt(2, songId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Song Removed from Playlist Successfully!");
            } else {
                System.out.println("Song Not Found in This Playlist!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 10. LinkedList Playlist Management
    public void displayPlaylistUsingLinkedList() {

        LinkedList<Song> playlistSongs = new LinkedList<>();

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            System.out.print("Enter Playlist ID: ");
            int playlistId = Integer.parseInt(sc.nextLine());

            String query =
                "SELECT s.song_id, s.song_name, s.artist, s.album, s.duration " +
                "FROM songs s " +
                "JOIN playlist_songs ps ON s.song_id = ps.song_id " +
                "WHERE ps.playlist_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, playlistId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Song song = new Song(
                    rs.getInt("song_id"),
                    rs.getString("song_name"),
                    rs.getString("artist"),
                    rs.getString("album"),
                    rs.getString("duration")
                );

                playlistSongs.add(song);
            }

            if (playlistSongs.isEmpty()) {

                System.out.println("No songs found in this playlist!");

            } else {

                System.out.println("\n===== LINKEDLIST PLAYLIST =====");

                for (Song song : playlistSongs) {
                    song.displaySong();
                }

                System.out.println("Total Songs: " +
                    playlistSongs.size());

                System.out.println("First Song: " +
                    playlistSongs.getFirst().getSongName());

                System.out.println("Last Song: " +
                    playlistSongs.getLast().getSongName());
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
