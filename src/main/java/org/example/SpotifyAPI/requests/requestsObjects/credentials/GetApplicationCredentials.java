package org.example.SpotifyAPI.requests.requestsObjects.credentials;

import org.example.SpotifyAPI.requests.AbstractRequest;
import org.example.env.httpConnection;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify API request to obtain application credentials using the Applicatio Credentials flow.
 * This request fetches an access token using the application's client ID and secret.
 * Extends {@link AbstractRequest} to inherit common request-building functionality.
 */
public class GetApplicationCredentials extends AbstractRequest<GetApplicationCredentials> {

    /**
     * Private constructor used by the builder to create a {@link GetApplicationCredentials} instance.
     * @param builder the builder containing configuration for this request
     */
    private GetApplicationCredentials(Builder builder) {
        super(builder);
    }

    /**
     * Builder class for constructing {@link GetApplicationCredentials} requests.
     * Implements the fluent builder pattern for easy request configuration.
     */
    public static class Builder extends AbstractRequest.Builder<GetApplicationCredentials, Builder> {

        /**
         * Returns the current builder instance.
         * Required by the abstract builder to enable fluent method chaining.
         * @return the builder itself
         */
        @Override
        protected Builder self() {
            return this;
        }

        /**
         * Builds a {@link GetApplicationCredentials} request using the current builder configuration.
         * Sets HTTP method to POST, encodes client credentials, adds appropriate headers,
         * and configures the base URL for token retrieval.
         * @return the constructed {@link GetApplicationCredentials} request
         */
        @Override
        public GetApplicationCredentials build() {
            setPost(
                    "grant_type=client_credentials" +
                            "&client_id=" + URLEncoder.encode(httpConnection.CLIENT_ID, StandardCharsets.UTF_8) +
                            "&client_secret=" + URLEncoder.encode(httpConnection.CLIENT_SECRET, StandardCharsets.UTF_8)
            );
            addHeader("Content-Type", "application/x-www-form-urlencoded");
            setBasePath(httpConnection.TOKEN_URL);
            return new GetApplicationCredentials(this);
        }
    }
}
