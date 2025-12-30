package org.example.SpotifyAPI.enums;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Maryna Korolova rpg461
 * Enum representing the different types of Spotify model objects.
 * Provides utility methods to get the enum from a string type.
 */
public enum ModelObjectTypes {

    ALBUM("album"),
    ARTIST("artist"),
    AUDIO_FEATURES("audio_features"),
    EPISODE("episode"),
    GENRE("genre"),
    PLAYLIST("playlist"),
    SHOW("show"),
    TRACK("track"),
    USER("user");

    private static final Map<String, ModelObjectTypes> map = new HashMap<>();

    static {
        for (ModelObjectTypes modelObjectType : ModelObjectTypes.values()) {
            map.put(modelObjectType.type, modelObjectType);
        }
    }

    public final String type;

    ModelObjectTypes(final String type) {
        this.type = type;
    }

    /**
     * Returns the ModelObjectTypes corresponding to the given string type.
     * @param type the string representation of the type
     * @return the corresponding ModelObjectTypes, or null if not found
     */
    public static ModelObjectTypes keyOf(String type) {
        return map.get(type);
    }

    /**
     * Returns the string representation of this model object type.
     * @return the type as a string
     */
    public String getType() {
        return this.type;
    }
}
