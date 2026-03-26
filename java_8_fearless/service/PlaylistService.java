package java_8_fearless.service;

import java.util.List;
import java.util.stream.Collectors;

import java_8_fearless.Model.Mood;
import java_8_fearless.Model.Song;
import java_8_fearless.interfaces.SongFilter;
import java_8_fearless.repository.SongRepository;

/**
 * Camada de regras de negócio.
 * Business logic layer.
 *
 * Demonstra Streams, Lambdas e Method References.
 * Demonstrates Streams, Lambdas and Method References.
 */
public class PlaylistService {

    private SongRepository repository;

    public PlaylistService(SongRepository repository) {
        this.repository = repository;
    }

    /**
     * Filtra músicas por humor usando Stream API.
     * Filters songs by mood using Stream API.
     *
     * Uso de Lambda expression.
     * Uses Lambda expression.
     */
    public List<Song> getPlaylistByMood(Mood mood) {
        return repository.findAll()
                .stream()
                .filter(song -> song.getMood() == mood)
                .collect(Collectors.toList());
    }

    /**
     * Method Reference para imprimir a playlist.
     * Method Reference to print playlist.
     */
    public void printPlaylist(List<Song> songs) {
        songs.forEach(System.out::println); // method reference
    }

    /**
     * Uso de interface funcional.
     * Functional interface usage.
     */
    public List<Song> filterSongs(SongFilter filter) {
        return repository.findAll()
                .stream()
                .filter(filter::test)
                .collect(Collectors.toList());
    }

    /**
     * Demonstra processamento paralelo.
     * Demonstrates parallel processing.
     *
     * Parallel Stream (concorrência simples).
     * Parallel Stream (simple concurrency).
     */
    public void printParallel(Mood mood) {
        repository.findAll()
                .parallelStream()
                .filter(song -> song.getMood() == mood)
                .forEach(System.out::println);
    }
}