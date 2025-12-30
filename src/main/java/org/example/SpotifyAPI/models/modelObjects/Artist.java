package org.example.SpotifyAPI.models.modelObjects;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * @author Maryna Korolova rpg461
 * Represents a Spotify artist with detailed information.
 * Contains the artist's ID, name, type, images, popularity, followers, and genres.
 * This class is immutable and can be constructed using the {@link Builder}.
 * A {@link JsonParser} is provided for parsing JSON responses into {@link Artist} instances.
 */
public class Artist extends AbstractModelObjectSpotify {

    private final String id;//
    private final String name;//
    private final ModelObjectTypes type;//

    private final Image[] img;//

    private final Integer popularity;//
    private final Followers followers;//
    private final String genres;//

    protected Artist(final Builder builder) {
        super(builder);
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;

        this.img = builder.img;

        this.popularity = builder.popularity;
        this.followers = builder.followers;
        this.genres = builder.genres;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public ModelObjectTypes getType() {return type;}

    public Image[] getImg() {return img;}

    public Integer getPopularity() {return popularity;}
    public Followers getFollowers() {return followers;}
    public String getGenres() {return genres;}

    @Override
    public String toString() {
        return "Artist:\n" +
                "\tId: " + id + ", " +
                "\tName: " + name + ", " +
                "\tType: " + type + ", " +

                "\tImg: " + Arrays.toString(this.img) + ", " +

                "\tPopularity: " + popularity + ", " +
                "\tFollowers: " + this.followers + ", " +
                "\tGenres: " + this.genres;
    }

    @Override
    public Track.Builder builder() {
        return new Track.Builder();
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private String id;
        private String name;
        private ModelObjectTypes type;

        private Image[] img;

        private Integer popularity;
        private Followers followers;
        private String genres;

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

        public Builder setImg(Image[] img) {
            this.img = img;
            return this;
        }

        public Builder setPopularity(Integer popularity) {
            this.popularity = popularity;
            return this;
        }

        public Builder setFollowers(Followers followers) {
            this.followers = followers;
            return this;
        }

        public Builder setGenres(String genres) {
            this.genres = genres;
            return this;
        }

        @Override
        public Artist build() {
            return new Artist(this);
        }

    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Artist> {

        public JsonParser() {
            super();
        }

        @Override
        public Artist createModelObject(JsonObject jsonObject) {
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
                    .setImg(
                            hasAndNotNull(jsonObject, "img")
                                    ? new Image.JsonParser().createModelObjectArray(
                                    jsonObject.getAsJsonArray("img"))
                                    : null)
                    .setPopularity(
                            hasAndNotNull(jsonObject, "popularity")
                                    ? jsonObject.get("popularity").getAsInt()
                                    : null
                    )
                    .setFollowers(
                            hasAndNotNull(jsonObject, "followers")
                                    ? new Followers.JsonParser().createModelObject(
                                    jsonObject.getAsJsonObject("followers"))
                                    : null)
                    .setGenres( // maybe change later for separated class
                            hasAndNotNull(jsonObject, "genres")
                                    ? StreamSupport.stream(jsonObject.getAsJsonArray("genres").spliterator(), false)
                                    .map(JsonElement::getAsString)
                                    .collect(Collectors.joining(", "))
                                    : null)
                    .build();
        }

        @Override
        public Artist[] createModelObjectArray(JsonArray jsonArray) {
            Artist[] array = new Artist[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }

    }
}
