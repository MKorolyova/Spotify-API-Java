package org.example.SpotifyAPI;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class AuthServer {

    private static AuthServer instance;
    private HttpServer server;
    private volatile String authCode; // потокобезопасно

    private AuthServer(int port) throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/callback", exchange -> {
            String query = exchange.getRequestURI().getQuery();
            if (query != null && query.contains("code=")) {
                authCode = query.split("code=")[1].split("&")[0];

                String msg = "Spotify authorization successful! You can close this tab.";
                exchange.sendResponseHeaders(200, msg.length());
                exchange.getResponseBody().write(msg.getBytes());
            }
            exchange.close();
        });

        server.start();
        System.out.println("SERVER STARTED on http://127.0.0.1:" + port + "/callback");
    }

    public static synchronized AuthServer getInstance() throws IOException {
        if (instance == null) {
            instance = new AuthServer(3000);
        }
        return instance;
    }

    public String waitForCode() {
        System.out.println("Waiting for auth code...");
        while (authCode == null) {
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        }
        return authCode;
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
            System.out.println("SERVER STOPPED");
        }
    }
}
