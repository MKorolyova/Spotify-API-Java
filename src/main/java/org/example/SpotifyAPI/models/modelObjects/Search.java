package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

public class Search extends AbstractModelObjectSpotify {
    /** A paging object containing album search results. */
    private final Paging<AlbumSimplified> albums;
    /** A paging object containing artist search results. */
    private final Paging<Artist> artists;
    /** A paging object containing track search results. */
    private final Paging<Track> tracks;

    private Search(final Builder builder) {
        super(builder);
        this.albums = builder.albums;
        this.artists = builder.artists;
        this.tracks = builder.tracks;
    }

    /**
     * Get the album objects contained in the search result object.
     * @return Albums from the search result.
     */
    public Paging<AlbumSimplified> getAlbums() {
        return albums;
    }

    /**
     * Get the artist objects contained in the search result object.
     * @return Artists from the search result.
     */
    public Paging<Artist> getArtists() {
        return artists;
    }


    /**
     * Get the track objects contained in the search result object.
     * @return Tracks from the search result.
     */
    public Paging<Track> getTracks() {
        return tracks;
    }

    @Override
    public String toString() {
        return "Search:\n" +
                "\tAlbums: " + albums + ", " +
                "\tArtists: " + artists + ", " +
                "\tTracks: " + tracks + ", ";
    }

    @Override
    public Builder builder() {
        return new Builder();
    }

    /**
     * Builder class for building {@link Search} instances.
     */
    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private Paging<AlbumSimplified> albums;
        private Paging<Artist> artists;
        private Paging<Track> tracks;

        /**
         * Default constructor.
         */
        public Builder() {
            super();
        }

        /**
         * The albums setter.
         * @param albums Albums from the search result.
         * @return  {@link Search.Builder}.
         */
        public Builder setAlbums(Paging<AlbumSimplified> albums) {
            this.albums = albums;
            return this;
        }

        /**
         * The artists setter.
         * @param artists Artists from the search result.
         * @return {@link Search.Builder}.
         */
        public Builder setArtists(Paging<Artist> artists) {
            this.artists = artists;
            return this;
        }


        /**
         * The tracks setter.
         * @param tracks Tracks from the search result.
         * @return A {@link Search.Builder}.
         */
        public Builder setTracks(Paging<Track> tracks) {
            this.tracks = tracks;
            return this;
        }

        @Override
        public Search build() {
            return new Search(this);
        }
    }

    /**
     * JsonUtil class for building {@link Search} instances.
     */
    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Search> {

        /**
         * Default constructor.
         */
        public JsonParser() {
            super();
        }

        public Search createModelObject(JsonObject jsonObject) {

            if (jsonObject == null || jsonObject.isJsonNull()) return null;

            return new Search.Builder()
                    .setAlbums(
                            hasAndNotNull(jsonObject, "albums")
                                    ? new Paging.JsonParser<AlbumSimplified>(new AlbumSimplified.JsonParser()).createModelObject(
                                    jsonObject.getAsJsonObject("albums"))
                                    : null)
                    .setArtists(
                            hasAndNotNull(jsonObject, "artists")
                                    ? new Paging.JsonParser<Artist>(new Artist.JsonParser()).createModelObject(
                                    jsonObject.getAsJsonObject("artists"))
                                    : null)
                    .setTracks(
                            hasAndNotNull(jsonObject, "tracks")
                                    ? new Paging.JsonParser<Track>(new Track.JsonParser()).createModelObject(
                                    jsonObject.getAsJsonObject("tracks"))
                                    : null)
                    .build();
        }

        @Override
        public Search[] createModelObjectArray(JsonArray jsonArray) {
            Search[] array = new Search[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }
}
