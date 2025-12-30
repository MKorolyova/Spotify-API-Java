package org.example.SpotifyAPI.httpManagers;


import org.example.SpotifyAPI.requests.Request;

import java.io.IOException;

/**
 * @author Maryna Korolova rpg461
 * HttpManager is an interface for executing HTTP requests.
 * Implementations of this interface define how a Request is sent and how the response is returned.
 */
public interface HttpManager {
    String execute(Request request) throws IOException, InterruptedException ;
}
