package org.example.SpotifyAPI.requests.requestsObjects;

import org.example.SpotifyAPI.requests.AbstractRequest;

import java.util.Objects;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify API request to retrieve information about a specific artist.
 * Extends {@link AbstractRequest} to inherit common request-building functionality.
 */
public class GetArtist extends AbstractRequest<GetArtist>{
    private GetArtist(Builder builder) {
        super(builder);
    }

    public static class Builder extends AbstractRequest.Builder<GetArtist, Builder> {

        String id;

        public Builder(String accessToken) {
            super();
            this.setAccessToken(accessToken);
        }

        public Builder setId(String id) {
            this.id=id;
            return this;
        }

        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public GetArtist build() {
            setGet();
            addHeader("Content-Type", "application/json");
            this.addPath("/artists/{id}");
            this.addPathParam("id", Objects.requireNonNull(this.id, "Track id must be set"));
            return new GetArtist(this);
        }
    }
}
