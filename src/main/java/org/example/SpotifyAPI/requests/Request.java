package org.example.SpotifyAPI.requests;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.http.HttpRequest;

/**
 * @author Maryna Korolova rpg461
 * Generic interface representing an HTTP request to the Spotify API.
 * Provides methods to execute the request and retrieve the underlying {@link HttpRequest}.
 * @param <T> the specific type of request implementing this interface
 */
public interface Request<T> {

    /**
     * Executes the request and returns the response as a {@link String}.
     * @return the response body as a string
     * @throws IOException if an I/O error occurs when sending or receiving
     * @throws InterruptedException if the operation is interrupted
     */
    String execute() throws IOException, InterruptedException, URISyntaxException;

    /**
     * Returns the {@link HttpRequest} object representing this request.
     * @return the HTTP request
     */
    HttpRequest getHttpRequest();

    /**
     * Generic builder interface for constructing {@link Request} instances.
     * Provides a fluent API for setting HTTP method, headers, query parameters, and base path.
     *
     * @param <T> the type of {@link Request} being built
     * @param <B> the type of the builder itself for fluent method chaining
     */
    interface Builder<T extends Request<T>, B extends Builder<T, B>> {

        /**
         * Sets the HTTP method (GET, POST, PUT, DELETE, etc.) for the request.
         *
         * @param method the HTTP method as a string
         * @return the builder instance for chaining
         */
        B method(String method);

        /**
         * Sets the base path (endpoint URL) for the request.
         *
         * @param basePath the base path of the API endpoint
         * @return the builder instance for chaining
         */
        B basePath(String basePath);

        /**
         * Adds a header to the request.
         *
         * @param key the header name
         * @param value the header value
         * @return the builder instance for chaining
         */
        B addHeader(String key, String value);

        /**
         * Adds a query parameter to the request URL.
         *
         * @param key the parameter name
         * @param value the parameter value
         * @return the builder instance for chaining
         */
        B addQueryParam(String key, String value);

        /**
         * Builds the {@link Request} instance based on the current builder configuration.
         *
         * @return the constructed request object
         */
        T build();
    }
}
