package org.example.SpotifyAPI.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.Serializable;

/**
 * @author Maryna Korolova rpg461
 * Base interface for all Spotify model objects.
 * Provides a contract for building model instances and parsing JSON data into models.
 * Implements {@link Serializable} to allow model objects to be serialized.
 */
public interface ModelObjectSpotify extends Serializable {

    /**
     * Returns a new builder instance for constructing the model object.
     * @return a {@link Builder} to build the model object
     */
    Builder builder();

    /**
     * Base interface for building model objects.
     * Each implementing model should provide a builder that constructs its instances.
     */
    interface Builder {
        /**
         * Constructs the model object using the builder's configuration.
         * @return a fully constructed {@link ModelObjectSpotify} instance
         */
        ModelObjectSpotify build();
    }

    /**
     * Base interface for parsing JSON into model objects.
     * Supports parsing single objects, arrays, and paginated responses.
     * @param <T> the type of model object being parsed
     */
    interface JsonParser<T> {

        /**
         * Checks whether a JSON object contains a specific member and that the member is not null.
         * @param jsonObject the JSON object to check
         * @param memberName the name of the member to test
         * @return {@code true} if the field exists and is not null, {@code false} otherwise
         */
        boolean hasAndNotNull(final JsonObject jsonObject, final String memberName);

        /**
         * Parses a single JSON object into a model object.
         * @param jsonObject the JSON object representing the model
         * @return an instance of the model object
         */
        T createModelObject(final JsonObject jsonObject);

        /**
         * Parses a JSON array into an array of model objects.
         * @param jsonArray the JSON array containing multiple model objects
         * @return an array of model objects
         */
        T[] createModelObjectArray(final JsonArray jsonArray);

    }
}
