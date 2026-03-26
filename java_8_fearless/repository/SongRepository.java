package java_8_fearless.repository;

import java.util.ArrayList;
import java.util.List;

import java_8_fearless.Model.Mood;
import java_8_fearless.Model.Song;

import java.time.LocalDate;
import java.util.Optional;

/**
 * Simula uma fonte de dados em memória.
 * Simulates an in-memory data source.
 *
 * Demonstra uso de Optional e Stream API.
 * Demonstrates Optional and Stream API usage.
 */
public class SongRepository {

    private List<Song> songs = new ArrayList<>();

    public SongRepository() {
        // Uso do LocalDate (Java 8 Date API)
        // Using LocalDate (Java 8 Date API)
        songs.add(new Song(1L, "Love Story", "Fearless", Mood.HAPPY, LocalDate.of(2008, 9, 12)));
        songs.add(new Song(2L, "You Belong With Me", "Fearless", Mood.HAPPY, LocalDate.of(2008, 11, 11)));
        songs.add(new Song(3L, "All Too Well", "Red", Mood.HEARTBREAK, LocalDate.of(2012, 10, 22)));
        songs.add(new Song(4L, "Blank Space", "1989", Mood.EMPOWERED, LocalDate.of(2014, 11, 10)));
        songs.add(new Song(5L, "Cardigan", "Folklore", Mood.CHILL, LocalDate.of(2020, 7, 24)));
        songs.add(new Song(6L, "Anti-Hero", "Midnights", Mood.SAD, LocalDate.of(2022, 10, 21)));
    }

    public List<Song> findAll() {
        return songs;
    }

    /**
     * Usa Optional para evitar NullPointerException.
     * Uses Optional to avoid NullPointerException.
     *
     * Stream + Lambda expression.
     * Stream + expressão lambda.
     */
    public Optional<Song> findById(Long id) {
        return songs.stream()
                .filter(song -> song.getId().equals(id)) // lambda
                .findFirst(); // retorna Optional / returns Optional
    }
}

