package org.example.SpotifyAPI.models.modelObjects;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;

/**
 * @author Maryna Korolova rpg461
 * Represents a simplified version of a Spotify artist.
 * Contains basic information such as the artist's ID, name, type, and images.
 * This class is immutable and can be constructed using the {@link Builder}.
 * A {@link JsonParser} is provided for parsing JSON responses into {@link ArtistSimplified} instances.
 */
public class ArtistSimplified extends AbstractModelObjectSpotify {

    private final String id;
    private final String name;
    private final ModelObjectTypes type;

    private final Image[] img;

    protected ArtistSimplified(final Builder builder) {
        super(builder);
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;

        this.img = builder.img;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public ModelObjectTypes getType() {return type;}

    public Image[] getImg() {return img;}

    @Override
    public String toString() {
        return "Artist:\n" +
                "\tId: " + id + ", " +
                "\tName: " + name + ", " +
                "\tType: " + type + ", " +
                "\tImg: " + Arrays.toString(img);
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

        @Override
        public ArtistSimplified build() {
            return new ArtistSimplified(this);
        }

    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<ArtistSimplified> {

        public JsonParser() {
            super();
        }

        @Override
        public ArtistSimplified createModelObject(JsonObject jsonObject) {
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
                    .build();
        }

        @Override
        public ArtistSimplified[] createModelObjectArray(JsonArray jsonArray) {
            ArtistSimplified[] array = new ArtistSimplified[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }

    }
}
