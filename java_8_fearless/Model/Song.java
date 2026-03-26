package java_8_fearless.Model;

import java.time.LocalDate;

/**
 * POJO clássico do Java 8.
 * Classic Java 8 POJO.
 *
 * Representa uma música de uma determinada era.
 * Represents a song from a specific era.
 */
public class Song {

    private Long id;
    private String name;
    private String era;
    private Mood mood;

    // API de data do Java 8 (imutável e thread-safe)
    // Java 8 Date/Time API (immutable and thread-safe)
    private LocalDate releaseDate;

    public Song(Long id, String name, String era, Mood mood, LocalDate releaseDate) {
        this.id = id;
        this.name = name;
        this.era = era;
        this.mood = mood;
        this.releaseDate = releaseDate;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEra() {
        return era;
    }

    public Mood getMood() {
        return mood;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    @Override
    public String toString() {
        return name + " (" + era + ") - " + mood;
    }
}
