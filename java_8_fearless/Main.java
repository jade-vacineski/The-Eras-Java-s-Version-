package java_8_fearless;

import java.util.List;

import java_8_fearless.Model.Mood;
import java_8_fearless.Model.Song;
import java_8_fearless.repository.SongRepository;
import java_8_fearless.service.PlaylistService;

import java.util.Base64;

/**
 * Classe principal da aplicação.
 * Application entry point.
 *
 * Demonstra várias features do Java 8.
 * Demonstrates multiple Java 8 features.
 */
public class Main {

    public static void main(String[] args) {

        SongRepository repository = new SongRepository();
        PlaylistService service = new PlaylistService(repository);

        //Stream + Lambda
        //Generate playlist using Stream + Lambda
        List<Song> heartbreakPlaylist = service.getPlaylistByMood(Mood.HEARTBREAK);

        System.out.println("HEARTBREAK PLAYLIST:");
        service.printPlaylist(heartbreakPlaylist);

        //Optional
        //Optional usage (null safety)
        repository.findById(1L)
                .ifPresent(song -> System.out.println("\nFound: " + song.getName()));

        //Functional Interface
        //Filtering using functional interface
        List<Song> happySongs = service.filterSongs(song -> song.getMood() == Mood.HAPPY);

        System.out.println("\n HAPPY SONGS:");
        happySongs.forEach(System.out::println);

        //Parallel Stream
        //Parallel processing
        System.out.println("\n PARALLEL CHILL SONGS:");
        service.printParallel(Mood.CHILL);

        //Base64 encoding
        // Base64 example
        String encoded = Base64.getEncoder()
                .encodeToString("Swiftify".getBytes());

        System.out.println("\nEncoded project name: " + encoded);
    }
}