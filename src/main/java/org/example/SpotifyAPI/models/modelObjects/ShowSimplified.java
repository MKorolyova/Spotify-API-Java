package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;

/**
 * @author Maryna Korolova rpg461
 * Represents a simplified Spotify Show object.
 * Contains basic information such as ID, name, type, and associated images.
 * Extends {@link AbstractModelObjectSpotify} to provide shared model functionality.
 */
public class ShowSimplified extends AbstractModelObjectSpotify {

    private final String id;
    private final String name;
    private final ModelObjectTypes type;

    private final Image[] img;

    private ShowSimplified(final Builder builder) {
        super(builder);
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;

        this.img = builder.img;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public ModelObjectTypes getType() {return type;}

    public Image[] getImage() {return img;}

    @Override
    public String toString() {
        return "Show:\n" +
                "\tId: " + id + ", " +
                "\tName: " + name + ", " +
                "\tType: " + type + ", " +

                "\tImage: " + Arrays.toString(img);
    }


    @Override
    public Builder builder() {
        return new Builder();
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {

        private  String id;
        private  String name;
        private  ModelObjectTypes type;

        private  Image[] img;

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

        public Builder setImage(Image[] img) {
            this.img = img;
            return this;
        }

        @Override
        public ShowSimplified build() {
            return new ShowSimplified(this);
        }

    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<ShowSimplified> {

        public JsonParser() {
            super();
        }

        public ShowSimplified createModelObject(JsonObject jsonObject) {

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
                    .setImage(
                            hasAndNotNull(jsonObject, "img")
                                    ? new Image.JsonParser().createModelObjectArray(
                                    jsonObject.getAsJsonArray("img"))
                                    : null)
                    .build();
        }

        @Override
        public ShowSimplified[] createModelObjectArray(JsonArray jsonArray) {
            ShowSimplified[] array = new ShowSimplified[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }

    }
}