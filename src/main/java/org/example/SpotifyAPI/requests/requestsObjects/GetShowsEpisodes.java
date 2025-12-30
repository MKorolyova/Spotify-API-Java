package org.example.SpotifyAPI.requests.requestsObjects;

import org.example.SpotifyAPI.requests.AbstractRequest;

import java.util.Objects;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify API request to retrieve the episodes (tracks) of a specific show or album.
 * Extends {@link AbstractRequest} to inherit common request-building functionality.
 */
public class GetShowsEpisodes extends AbstractRequest<GetShowsEpisodes> {

    private GetShowsEpisodes(Builder builder) {
        super(builder);
    }

    public static class Builder extends AbstractRequest.Builder<GetShowsEpisodes, Builder> {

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
        public GetShowsEpisodes build() {
            setGet();
            addHeader("Content-Type", "application/json");
            addPath("/albums/{id}/tracks");
            this.addPathParam("id", Objects.requireNonNull(this.id, "Track id must be set"));
            return new GetShowsEpisodes(this);
        }
    }
}
