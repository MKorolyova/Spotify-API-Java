package org.example.SpotifyAPI.enums;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Maryna Korolova rpg461
 * Enum representing the different types of Spotify albums.
 * Provides utility methods to get the enum from a string type.
 */
public enum AlbumTypes {
    ALBUM("album"),
    SINGLE("single"),
    COMPILATION("compilation");

    private static final Map<String, AlbumTypes> map = new HashMap<>();

    static {
        for (AlbumTypes albumType : AlbumTypes.values()) {
            map.put(albumType.type, albumType);
        }
    }

    public final String type;

    AlbumTypes(final String type) {
        this.type = type;
    }

    /**
     * Returns the AlbumTypes corresponding to the given string type.
     * @param type the string representation of the album type
     * @return the corresponding AlbumTypes, or null if not found
     */
    public static AlbumTypes keyOf(String type) {
        return map.get(type);
    }

    /**
     * Returns the string representation of this album type.
     * @return the album type as a string
     */
    public String getType() {
        return this.type;
    }
}
