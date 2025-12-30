package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;
import java.util.Objects;


/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify Track object.
 * Contains information such as ID, name, type, popularity, playability, album, and artists.
 * Extends {@link AbstractModelObjectSpotify} to provide shared model object functionality.
 */
public class Track extends AbstractModelObjectSpotify {

    private final String id;
    private final String name;
    private final ModelObjectTypes type;

    private final Boolean isPlayable;
    private final AlbumSimplified album;
    private final ArtistSimplified[] artists;

    private final Integer popularity;

    private Track(final Builder builder) {
        super(builder);
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;
        this.isPlayable = builder.isPlayable;

        this.popularity = builder.popularity;
        this.album = builder.album;
        this.artists = builder.artists;

    }

    public String getId() {return id;}
    public String getName() {return name;}
    public ModelObjectTypes getType() {return type;}
    public Boolean getIsPlayable() {return isPlayable;}
    public Integer getPopularity() {return popularity;}
    public AlbumSimplified getAlbum() {return album;}
    public ArtistSimplified[] getArtists() {return artists;}

    @Override
    public String toString() {
        return "Track:\n" +
                "\tId: " + id + ", " +
                "\tName: " + name + ", " +
                "\tType: " + type + ", " +
                "\tIs Playable: " + isPlayable + ", " +
                "\tPopularity: " + popularity + ", " +
                "\tAlbum: " + album + ", " +
                "\tArtists: " + Arrays.toString(artists);
    }

    @Override
    public Builder builder() {
        return new Builder();
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private String id;
        private String name;
        private ModelObjectTypes type;
        private Boolean isPlayable;
        private Integer popularity;
        private AlbumSimplified album;
        private ArtistSimplified[] artists;

        public Builder() {
            super();
        }

        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setType(ModelObjectTypes modelObjectTypes) {
            this.type = modelObjectTypes;
            return this;
        }

        public Builder setIsPlayable(Boolean isPlayable) {
            this.isPlayable = isPlayable;
            return this;
        }

        public Builder setPopularity(Integer popularity) {
            this.popularity = popularity;
            return this;
        }

        public Builder setAlbum(AlbumSimplified album) {
            this.album = album;
            return this;
        }

        public Builder setArtists(ArtistSimplified... artists) {
            this.artists = artists;
            return this;
        }

        @Override
        public Track build() {
            return new Track(this);
        }

    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Track> {

        public JsonParser() {
            super();
        }

        public Track createModelObject(JsonObject jsonObject) {

            if (jsonObject == null || jsonObject.isJsonNull()) return null;

            return new Builder()
                    .setId(
                            hasAndNotNull(jsonObject, "id")
                                    ? jsonObject.get("id").getAsString()
                                    : null)
                    .setName(
                            hasAndNotNull(jsonObject, "name")
                                    ? jsonObject.get("name").getAsString()
                                    : null)
                    .setType(
                            hasAndNotNull(jsonObject, "type")
                                    ? ModelObjectTypes.keyOf(
                                    jsonObject.get("type").getAsString().toLowerCase())
                                    : null)
                    .setIsPlayable(
                            hasAndNotNull(jsonObject, "is_playable")
                                    ? jsonObject.get("is_playable").getAsBoolean()
                                    : null)
                    .setPopularity(
                            hasAndNotNull(jsonObject, "popularity")
                                    ? jsonObject.get("popularity").getAsInt()
                                    : null)
                    .setAlbum(
                            hasAndNotNull(jsonObject, "album")
                                    ? new AlbumSimplified.JsonParser().createModelObject(
                                    jsonObject.getAsJsonObject("album"))
                                    : null)
                    .setArtists(
                            hasAndNotNull(jsonObject, "artists")
                                    ? new ArtistSimplified.JsonParser().createModelObjectArray(
                                    jsonObject.getAsJsonArray("artists"))
                                    : null)
                    .build();
        }

        @Override
        public Track[] createModelObjectArray(JsonArray jsonArray) {
            Track[] array = new Track[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Track track = (Track) o;
        return Objects.equals(id, track.id) && Objects.equals(name, track.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
