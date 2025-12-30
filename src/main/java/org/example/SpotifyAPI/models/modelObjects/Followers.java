package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

/**
 * @author Maryna Korolova rpg461
 * Represents the followers of a Spotify artist entity.
 * Contains the total number of followers.
 * This class is immutable and can be constructed using the {@link Builder}.
 * It also provides a {@link JsonParser} for parsing JSON responses into {@link Followers} instances.
 */
public class Followers extends AbstractModelObjectSpotify {

    private final Integer total;

    private Followers(final Builder builder) {
        super(builder);
        this.total = builder.total;
    }

    public Integer getTotal() {return this.total;}

    @Override
    public String toString() {
        return "Followers:\n" +
                "\tTotal: " + this.total;
    }

    @Override
    public Image.Builder builder() {
        return null;
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {

        private Integer total;

        public Builder() {
            super();
        }

        public Builder setTotal(Integer total) {
            this.total = total;
            return this;
        }

        @Override
        public Followers build() {
            return new Followers(this);
        }
    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Followers> {

        public JsonParser() {
            super();
        }

        @Override
        public Followers createModelObject(JsonObject jsonObject) {
            if (jsonObject == null || jsonObject.isJsonNull()) return null;

            return new Builder()
                    .setTotal(
                            hasAndNotNull(jsonObject, "total")
                                    ? jsonObject.get("total").getAsInt()
                                    : null)
                    .build();
        }

        @Override
        public Followers[] createModelObjectArray(JsonArray jsonArray) {
            Followers[] array = new Followers[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }
}
