package org.example.SpotifyAPI.requests.requestsObjects;

import org.example.SpotifyAPI.requests.AbstractRequest;

import java.util.Objects;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify API request to retrieve search based on query and searing item type.
 * Extends {@link AbstractRequest} to inherit common request-building functionality.
 */
public class MakeSearch extends AbstractRequest<MakeSearch> {

    private MakeSearch(Builder builder) {
        super(builder);
    }

    public static class Builder extends AbstractRequest.Builder<MakeSearch, Builder> {

        String q;
        String type;
        String offset;
        String limit;

        public Builder(String accessToken) {
            super();
            this.setAccessToken(accessToken);
        }

        public Builder setQuery(String q){
            this.q = q;
            return this;
        }

        public Builder setType(String type) {
            this.type = type;
            return this;
        }

        public Builder setOffset(String offset) {
            this.offset = offset;

            return this;
        }

        public Builder setLimit(String limit) {
            this.limit = limit;
            return this;
        }

        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public MakeSearch build() {
            setGet();
            addHeader("Content-Type", "application/json");
            addPath("/search");
            this.addQueryParam("q", Objects.requireNonNull(this.q, "Query must be set"));
            this.addQueryParam("type", Objects.requireNonNull(this.type, "Type must be set"));
            if (this.offset != null) this.addQueryParam("offset", offset);
            if (this.limit != null) addQueryParam("limit", this.limit);
            return new MakeSearch(this);
        }
    }
}
