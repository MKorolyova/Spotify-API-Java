package org.example.SpotifyAPI.models.modelObjects;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.AlbumTypes;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;

/**
 * @author Maryna Korolova rpg461
 * Represents a full Spotify album with detailed information.
 * Contains album ID, name, type, tracks, artists, total tracks, album type, images, popularity, and release date.
 * This class is immutable and can be constructed using the {@link Builder}.
 * Use {@link JsonParser} to parse JSON responses into {@link Album} instances.
 */
public class Album extends AbstractModelObjectSpotify {

    private final String id;
    private final String name;
    private final ModelObjectTypes type;

    private final Paging<Track> tracks;
    private final ArtistSimplified[] artists;
    private final Integer totalTracks;
    private final AlbumTypes albumType;
    private final Image[] img;

    private final Integer popularity;
    private final String releaseDate;


    protected Album(Builder builder) {
        super(builder);
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;

        this.tracks = builder.tracks;
        this.artists = builder.artists;
        this.totalTracks = builder.totalTracks;
        this.albumType = builder.albumType;
        this.img = builder.img;

        this.popularity = builder.popularity;
        this.releaseDate = builder.releaseDate;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public ModelObjectTypes getType() {return type;}

    public Paging<Track> getTracks() {return tracks;}
    public ArtistSimplified[] getArtists() {return artists;}
    public Integer getTotalTracks() {return totalTracks;}
    public AlbumTypes getAlbumType() {return albumType;}
    public Image[] getImg() {return img;}

    public Integer getPopularity() {return popularity;}
    public String getReleaseDate() {return releaseDate;}

    @Override
    public String toString() {
        return "Album:\n" +
                "\tId: " + this.id + ", " +
                "\tName: " + this.name + ", " +
                 "\tType: " + this.type + ", " +

                "\tTracks: " + this.tracks + ", " +
                "\tArtists: " + Arrays.toString(this.artists) + ", " +
                "\tTotal tracks: " + this.totalTracks + ", " +
                "\tAlbum type: " + this.albumType + ", " +
                "\tImg: " + Arrays.toString(this.img) + ", " +

                "\tPopularity: " + this.popularity + ", " +
                "\tRelease Date: " + this.releaseDate;
    }

    @Override
    public Builder builder() {
        return new Builder();
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private String id;
        private String name;
        private ModelObjectTypes type;

        private Paging<Track> tracks;
        private ArtistSimplified[] artists;
        private Integer totalTracks;
        private AlbumTypes albumType;
        private Image[] img;

        private Integer popularity;
        private String releaseDate;

        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setType(ModelObjectTypes type) {
            this.type = type;
            return this;
        }

        public Builder setTracks(Paging<Track> tracks) {
            this.tracks = tracks;
            return this;
        }

        public Builder setArtists(ArtistSimplified[] artists) {
            this.artists = artists;
            return this;
        }

        public Builder setTotalTracks(Integer totalTracks) {
            this.totalTracks = totalTracks;
            return this;
        }

        public Builder setAlbumType(AlbumTypes albumType) {
            this.albumType = albumType;
            return this;
        }

        public Builder setImg(Image[] img) {
            this.img = img;
            return this;
        }

        public Builder setPopularity(Integer popularity) {
            this.popularity = popularity;
            return this;
        }

        public Builder setReleaseDate(String releaseDate) {
            this.releaseDate = releaseDate;
            return this;
        }


        @Override
        public Album build() {
            return new Album(this);
        }
    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Album> {

        public JsonParser() {
            super();
        }

        public Album createModelObject(JsonObject jsonObject) {

            if (jsonObject == null || jsonObject.isJsonNull()) return null;

            return new Builder()
                    .setId(
                            hasAndNotNull(jsonObject, "id")
                                    ? jsonObject.get("id").getAsString()
                                    : null)
                    .setName(
                            hasAndNotNull(jsonObject, "name")
                                    ? jsonObject.get("name").getAsString()
                                    :null)
                    .setType(
                            hasAndNotNull(jsonObject, "type")
                                    ? ModelObjectTypes.keyOf(jsonObject.get("type").getAsString())
                                    :null)
                    .setTracks(
                            hasAndNotNull(jsonObject, "tracks")
                                    ? new Paging.JsonParser<Track>(new Track.JsonParser()).createModelObject(
                                    jsonObject.getAsJsonObject("tracks"))
                                    : null)
                    .setArtists(
                            hasAndNotNull(jsonObject, "artists")
                                    ? new ArtistSimplified.JsonParser().createModelObjectArray(
                                    jsonObject.getAsJsonArray("artists"))
                                    : null)
                    .setTotalTracks(
                            hasAndNotNull(jsonObject, "total_tacks")
                                    ? jsonObject.get("total_tracks").getAsInt()
                                    : null)
                    .setAlbumType(
                            hasAndNotNull(jsonObject, "album_type")
                                    ? AlbumTypes.keyOf(jsonObject.get("album_type").getAsString())
                                    : null)
                    .setImg(
                            hasAndNotNull(jsonObject, "images")
                                    ? new Image.JsonParser().createModelObjectArray(
                                    jsonObject.getAsJsonArray("images"))
                                    :null)
                    .setPopularity(
                            hasAndNotNull(jsonObject, "popularity")
                                    ? jsonObject.get("popularity").getAsInt()
                                    : null)
                    .setReleaseDate(
                            hasAndNotNull(jsonObject, "release_date")
                                    ? jsonObject.get("release_date").getAsString()
                                    : null)
                    .build();
        }

        @Override
        public Album[] createModelObjectArray(JsonArray jsonArray) {
            Album[] array = new Album[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }
}
