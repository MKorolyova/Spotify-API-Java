package org.example.SpotifyAPI.httpManagers;


import org.example.SpotifyAPI.requests.Request;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;

/**
 * @author Maryna Korolova rpg461
 * SpotifyHttpManager is an implementation of the HttpManager interface.
 * It executes HTTP requests using Java's built-in HttpClient.
 */
public class SpotifyHttpManager implements HttpManager {

    private final HttpClient httpClient;

    /**
     * Creates a new SpotifyHttpManager with a default HttpClient.
     */
    public SpotifyHttpManager() {
        this.httpClient = HttpClient.newHttpClient();
    }

    /**
     * Executes the given Request and returns the response body as a string.
     * @param request the HTTP request to execute
     * @return the response body from the server
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if the request is interrupted
     */
    @Override
    public String execute(Request request) throws IOException, InterruptedException {
        HttpResponse<String> response = httpClient.send(request.getHttpRequest(), HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}

