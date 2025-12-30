package org.example.SpotifyAPI.requests.requestsObjects;
import org.example.SpotifyAPI.requests.AbstractRequest;

import java.util.Objects;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify API request to retrieve information about a specific track.
 * Extends {@link AbstractRequest} to inherit common request-building functionality.
 */
public class GetTrack extends AbstractRequest<GetTrack> {

    private GetTrack(Builder builder) {
        super(builder);
    }

    public static class Builder extends AbstractRequest.Builder<GetTrack, Builder> {

        String id;

        public Builder(String accessToken) {
            super();
            this.setAccessToken(accessToken);
        }

        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public GetTrack build() {
            setGet();
            addHeader("Content-Type", "application/json");
            addPath("/tracks/{id}");
            this.addPathParam("id", Objects.requireNonNull(this.id, "Track id must be set"));
            return new GetTrack(this);
        }
    }
}