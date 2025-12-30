package org.example.SpotifyAPI.requests.requestsObjects;

import org.example.SpotifyAPI.requests.AbstractRequest;

import java.util.Objects;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify API request to retrieve albums of a specific artist.
 * Extends {@link AbstractRequest} to inherit common request-building functionality.
 */
public class GetArtistsAlbums extends AbstractRequest<GetArtistsAlbums> {

    private GetArtistsAlbums(Builder builder) {
        super(builder);
    }

    public static class Builder extends AbstractRequest.Builder<GetArtistsAlbums, Builder> {

        String id;

        public Builder(String accessToken) {
            super();
            this.setAccessToken(accessToken);
        }

        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        public Builder setLimit(String limit) {
            this.addQueryParam("limit", limit);
            return this;
        }

        public Builder setOffset(String offset) {
            this.addQueryParam("offset", offset);
            return this;
        }

        @Override
        public Builder self() {
            return this;
        }

        @Override
        public GetArtistsAlbums build() {
            setGet();
            addHeader("Content-Type", "application/json");
            addPath("/artists/{id}/albums");
            this.addPathParam("id", Objects.requireNonNull(this.id, "Track id must be set"));
            return new GetArtistsAlbums(this);
        }
    }
}
