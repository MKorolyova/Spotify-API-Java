package org.example;

import org.example.SpotifyAPI.SpotifyApi;
import org.example.SpotifyAPI.models.modelObjects.*;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, URISyntaxException, InterruptedException {

        SpotifyApi spotifyApi = new SpotifyApi();
        Scanner scanner = new Scanner(System.in);

        while(true){

            System.out.printf("Enter search request: ");
            String request = scanner.nextLine();

            long startTime = System.nanoTime();

            Search searchResult = spotifyApi.search(request, "all" );
            Track[]  tracks = searchResult.getTracks().getItems();
            AlbumSimplified[] albums = searchResult.getAlbums().getItems();

            long endTime = System.nanoTime();
            long durationInNano = endTime - startTime;

            for ( Track t : tracks){
                System.out.printf(t.toString());
            }

            for ( AlbumSimplified t : albums){
                System.out.printf(t.toString());
            }

            long durationInMilli = durationInNano / 1_000_000;

            System.out.println("\nExecution time in milliseconds : " + durationInMilli);

        }
    }
}
