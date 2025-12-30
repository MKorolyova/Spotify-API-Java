package org.example.SpotifyAPI.requests.requestsObjects.credentials;

import org.example.SpotifyAPI.requests.AbstractRequest;
import org.example.env.httpConnection;

/**
 * @author Maryna Korolova rpg461
 */
public class GetClientCredentials extends AbstractRequest<GetClientCredentials>{

        private GetClientCredentials(GetClientCredentials.Builder builder) {
            super(builder);
        }

        public static class Builder extends AbstractRequest.Builder<GetClientCredentials, GetClientCredentials.Builder> {

            String code;

            public Builder setCode(String code) {
                this.code = code;
                return this;
            }

            @Override
            protected GetClientCredentials.Builder self() {
                return this;
            }

            @Override
            public GetClientCredentials build() {
                setPost(
                        "grant_type=authorization_code" +
                        "&code=" + code  +
                        "&redirect_uri=" + java.net.URLEncoder.encode("http://127.0.0.1:3000/callback", java.nio.charset.StandardCharsets.UTF_8) +
                        "&client_id=" + httpConnection.CLIENT_ID+
                        "&client_secret=" + httpConnection.CLIENT_SECRET
                );
                addHeader("Content-Type", "application/x-www-form-urlencoded");
                setBasePath("https://accounts.spotify.com/api/token");
                return new GetClientCredentials(this);
            }
        }


}
