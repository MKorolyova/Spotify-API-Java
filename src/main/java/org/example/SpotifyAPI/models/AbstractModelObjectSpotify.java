package org.example.SpotifyAPI.models;

import com.google.gson.*;


/**
 * @author Maryna Korolova rpg461
 * Base abstract class for all Spotify model objects.
 * Provides shared logic for building and parsing model instances from JSON data.
 */
public abstract class AbstractModelObjectSpotify implements ModelObjectSpotify {

    /**
     * Protected constructor used by subclasses to initialize common fields.
     * @param builder the builder used to construct this model object
     */
    protected AbstractModelObjectSpotify(final Builder builder) {
        assert (builder != null);
    }

    /**
     * Returns a string representation of the model object.
     * @return a string describing the object
     */
    @Override
    public abstract String toString();

    /**
     * Base abstract builder class for model objects.
     * Provides a consistent structure for constructing model instances.
     */
    public static abstract class Builder implements ModelObjectSpotify.Builder {
        /**
         * Default constructor for the model object builder.
         */
        public Builder() {
            super();
        }
    }

    /**
     * Base abstract class for parsing JSON into model objects.
     * Handles conversion of both single objects and arrays of objects,
     * as well as paginated responses from the Spotify API.
     * @param <T> the type of model object being parsed
     */
    public static abstract class JsonParser<T> implements ModelObjectSpotify.JsonParser<T> {

        /**
         * Default constructor for the JSON parser.
         */
        public JsonParser() {
            super();
        }

        /**
         * Creates a model object from a single {@link JsonObject}.
         * @param jsonObject the JSON object representing the model
         * @return a model object instance
         */
        @Override
        public abstract T createModelObject(final JsonObject jsonObject);

        /**
         * Creates an array of model objects from a {@link JsonArray}.
         * @param jsonArray the JSON array containing multiple model objects
         * @return an array of model objects
         */
        @Override
        public abstract T[] createModelObjectArray(final JsonArray jsonArray);

        /**
         * Utility method to check whether a given JSON field exists and is not null.
         * @param jsonObject the JSON object to check
         * @param memberName the name of the member to test
         * @return {@code true} if the field exists and is not null, {@code false} otherwise
         */
        public boolean hasAndNotNull(final JsonObject jsonObject, final String memberName) {
            return jsonObject.has(memberName) && !jsonObject.get(memberName).isJsonNull();
        }
    }
}
