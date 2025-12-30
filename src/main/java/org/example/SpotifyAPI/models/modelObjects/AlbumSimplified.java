package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;

/**
 * @author Maryna Korolova rpg461
 * Represents a simplified Spotify album.
 * Contains basic information such as the album's ID, name, type, and images.
 * This class is immutable and can be constructed using the {@link Builder}.
 * A {@link JsonParser} is provided for parsing JSON responses into {@link AlbumSimplified} instances.
 */
public class AlbumSimplified extends AbstractModelObjectSpotify {

    private final String id;
    private final String name;
    private final ModelObjectTypes type;

    private final Image[] img;


    protected AlbumSimplified(Builder builder) {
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
        return "Album Simplified:\n" +
                "\tId: " + this.id + ", " +
                "\tName: " + this.name + ", " +
                "\tType: " + this.type + ", " +

                "\tImg: " + Arrays.toString(this.img);
    }

    @Override
    public Builder builder() {
        return new Builder();
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private String id;
        private String name;
        private ModelObjectTypes type;

        private Image[] img;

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

        public Builder setImg(Image[] img) {
            this.img = img;
            return this;
        }

        @Override
        public AlbumSimplified build() {
            return new AlbumSimplified(this);
        }
    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<AlbumSimplified> {

        public JsonParser() {
            super();
        }

        public AlbumSimplified createModelObject(JsonObject jsonObject) {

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
                                    ? ModelObjectTypes.keyOf(jsonObject.get("type").getAsString())
                                    : null)
                    .setImg(
                            hasAndNotNull(jsonObject, "images")
                                    ? new Image.JsonParser().createModelObjectArray(
                                    jsonObject.getAsJsonArray("images"))
                                    : null)
                    .build();
        }

        @Override
        public AlbumSimplified[] createModelObjectArray(JsonArray jsonArray) {
            AlbumSimplified[] array = new AlbumSimplified[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }
}
