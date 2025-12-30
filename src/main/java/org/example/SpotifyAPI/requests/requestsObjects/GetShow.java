package org.example.SpotifyAPI.requests.requestsObjects;

import org.example.SpotifyAPI.requests.AbstractRequest;
import java.util.Objects;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify API request to retrieve information about a specific show.
 * Extends {@link AbstractRequest} to inherit common request-building functionality.
 */
public class GetShow extends AbstractRequest<GetShow> {

    private GetShow(Builder builder) {
        super(builder);
    }

    public static class Builder extends AbstractRequest.Builder<GetShow, Builder> {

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
        public GetShow build() {
            setGet();
            addHeader("Content-Type", "application/json");
            addPath("/shows/{id}");
            this.addPathParam("id", Objects.requireNonNull(this.id, "Track id must be set"));
            return new GetShow(this);
        }
    }
}
