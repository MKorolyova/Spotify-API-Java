package org.example.SpotifyAPI.requests.requestsObjects;

import org.example.SpotifyAPI.requests.AbstractRequest;

public class PlaySong extends AbstractRequest<PlaySong> {
    private PlaySong(Builder builder) {
        super(builder);
    }

    public static class Builder extends AbstractRequest.Builder<PlaySong, PlaySong.Builder> {

        String trackId;

        public Builder(String accessToken) {
            super();
            this.setAccessToken(accessToken);
        }

        public Builder setTrackId(String trackId) {
            this.trackId=trackId;
            return this;
        }

        @Override
        protected PlaySong.Builder self() {
            return this;
        }

        @Override
        public PlaySong build() {
            setPut("{ \"uris\": [ \"" + "spotify:track:" + trackId + "\" ] }");
            addHeader("Content-Type", "application/json");
            addPath("/me/player/play");
            return new PlaySong(this);
        }
    }
}
