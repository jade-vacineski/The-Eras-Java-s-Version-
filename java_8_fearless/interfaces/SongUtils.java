package java_8_fearless.interfaces;

import java_8_fearless.Model.Mood;
import java_8_fearless.Model.Song;

/**
 * Demonstra método estático em interface.
 * Demonstrates static method in interface.
 */
public interface SongUtils {

    static boolean isHappy(Song song) {
        return song.getMood() == Mood.HAPPY;
    }
}