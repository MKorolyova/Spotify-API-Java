package org.example.SpotifyAPI.requests.requestsObjects.credentials;

import org.example.SpotifyAPI.requests.AbstractRequest;
import org.example.env.httpConnection;

import java.io.IOException;
import java.net.URISyntaxException;

public class GetClientCode extends AbstractRequest<GetClientCode> {


    private GetClientCode(GetClientCode.Builder builder) {
        super(builder);
    }

    @Override
    public String execute() throws IOException, InterruptedException, URISyntaxException {
        System.out.println(this.httpUriBuilder.build());
        java.awt.Desktop.getDesktop().browse(this.httpUriBuilder.build());
        System.out.println("Please log in through the browser…");
        return "";
    }

    public static class Builder extends AbstractRequest.Builder<GetClientCode, GetClientCode.Builder> {

        @Override
        protected GetClientCode.Builder self() {
            return this;
        }

        @Override
        public GetClientCode build() {
            setGet();
            setBasePath("https://accounts.spotify.com/authorize");
            addHeader("Content-Type", "application/x-www-form-urlencoded");
            addQueryParam("client_id",  httpConnection.CLIENT_ID);
            addQueryParam("response_type", "code");
            addQueryParam("redirect_uri", "http://127.0.0.1:3000/callback");
            addQueryParam("scope", "user-read-playback-state user-modify-playback-state");

            return new GetClientCode(this);
        }

    }
}
