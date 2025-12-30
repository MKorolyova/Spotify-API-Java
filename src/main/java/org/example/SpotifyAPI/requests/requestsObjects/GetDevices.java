package org.example.SpotifyAPI.requests.requestsObjects;

import org.example.SpotifyAPI.requests.AbstractRequest;

public class GetDevices extends AbstractRequest<GetDevices> {

     private GetDevices(Builder builder) {
            super(builder);
     }

    public static class Builder extends AbstractRequest.Builder<GetDevices, GetDevices.Builder> {

        public Builder(String accessToken) {
            super();
            this.setAccessToken(accessToken);
        }


        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public GetDevices build() {
            setGet();
            addHeader("Content-Type", "application/json");
            addPath("/me/player/devices");
            return new GetDevices(this);
        }
    }


}
