
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MusicManager manager = new MusicManager();

        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println("     MUSIC PLAYLIST MANAGER");
            System.out.println("=================================");

            System.out.println("1. Add Song");
            System.out.println("2. View All Songs");
            System.out.println("3. Search Song");
            System.out.println("4. Delete Song");
            System.out.println("5. Create Playlist");
            System.out.println("6. View All Playlists");
            System.out.println("7. Add Song to Playlist");
            System.out.println("8. View Songs in Playlist");
            System.out.println("9. Remove Song from Playlist");
            System.out.println("10. Display Playlist Using LinkedList");
            System.out.println("11. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: manager.addSong(); break;
                case 2: manager.viewAllSongs(); break;
                case 3: manager.searchSong(); break;
                case 4: manager.deleteSong(); break;
                case 5: manager.createPlaylist(); break;
                case 6: manager.viewAllPlaylists(); break;
                case 7: manager.addSongToPlaylist(); break;
                case 8: manager.viewSongsInPlaylist(); break;
                case 9: manager.removeSongFromPlaylist(); break;
                case 10: manager.displayPlaylistUsingLinkedList(); break;
                case 11:
                    System.out.println("Thank you for using Music Playlist Manager!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 11);

        sc.close();
    }
}
