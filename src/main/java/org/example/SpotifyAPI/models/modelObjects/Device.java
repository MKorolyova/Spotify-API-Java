package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;


/**
 * @author Maryna Korolova rpg461
 * Represents a full Spotify album with detailed information.
 * Contains album ID, name, type, tracks, artists, total tracks, album type, images, popularity, and release date.
 * This class is immutable and can be constructed using the {@link Builder}.
 * Use {@link JsonParser} to parse JSON responses into {@link Album} instances.
 */
public class Device extends AbstractModelObjectSpotify {


private final String id;
private final String name;
private final ModelObjectTypes type;
private final Boolean isActive;

protected Device(Builder builder) {
    super(builder);
    this.id = builder.id;
    this.name = builder.name;
    this.type = builder.type;
    this.isActive = builder.isActive;
}

public String getId() {return this.id;}
public String getName() {return this.name;}
public ModelObjectTypes getType() {return this.type;}
public Boolean getActive() {return this.isActive;}


@Override
public String toString() {
    return "Device:\n" +
            "\tId: " + this.id + ", " +
            "\tName: " + this.name + ", " +
            "\tType: " + this.type + ", " +
            "\tActive: " + this.isActive;
}

@Override
public Builder builder() {
    return new Builder();
}

    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private String id;
        private String name;
        private ModelObjectTypes type;
        private Boolean isActive;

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

        public Builder setActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }

        @Override
        public Device build() {
            return new Device(this);
        }
    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Device> {

        public JsonParser() {
            super();
        }

        public Device createModelObject(JsonObject jsonObject) {

            if (jsonObject == null || jsonObject.isJsonNull()) return null;

            return new Device.Builder()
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
                    .setActive(
                            hasAndNotNull(jsonObject, "is_active")
                                    ? jsonObject.get("is_active").getAsBoolean()
                                    : null)
                    .build();
        }

        @Override
        public Device[] createModelObjectArray(JsonArray jsonArray) {
            Device[] array = new Device[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }
}


