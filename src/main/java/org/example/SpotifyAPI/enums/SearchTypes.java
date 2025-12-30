package org.example.SpotifyAPI.enums;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Maryna Korolova rpg461
 * Enum representing the different types of items thay youser can search for.
 * Provides utility methods to get the enum from a string type.
 */
public enum SearchTypes {
    TRACK("track"),
    ARTIST("artist"),
    PLAYLIST("playlist"),
    ALBUM("album");

    private static final Map<String, SearchTypes> map = new HashMap<>();

    static {
        for (SearchTypes searchTypes : SearchTypes.values()) {
            map.put(searchTypes.type, searchTypes);
        }
    }

    public final String type;

    SearchTypes(final String type) {
        this.type = type;
    }

    /**
     * Returns the SearchTypes corresponding to the given string type.
     * @param type the string representation of the search type
     * @return the corresponding SearchTypes, or null if not found
     */
    public static SearchTypes keyOf(String type) {
        return map.get(type);
    }

    /**
     * Returns the string representation of this search type.
     * @return the search type as a string
     */
    public String getType() {
        return this.type;
    }

    public static String getAll() {
        return String.join(",",
                ALBUM.type,
                ARTIST.type,
                PLAYLIST.type,
                TRACK.type
        );
    }
}
