package java_8_fearless.interfaces;

import java_8_fearless.Model.Song;

/**
 * Interface funcional (Java 8).
 * Functional interface (Java 8).
 *
 * Permite passar comportamento como parâmetro.
 * Allows passing behavior as a parameter.
 */
@FunctionalInterface
public interface SongFilter {
    boolean test(Song song);
}
