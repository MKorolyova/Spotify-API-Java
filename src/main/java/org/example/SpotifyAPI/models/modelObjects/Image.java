package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

/**
 * @author Maryna Korolova rpg461
 * Represents an image object in Spotify API responses.
 * Contains the URL, height, and width of the image.
 * This class is immutable and can be constructed using the {@link Builder}.
 * It also provides a {@link JsonParser} for parsing JSON responses into {@link Image} instances.
 */
public class Image extends AbstractModelObjectSpotify {
    private final String url;
    private final Integer height;
    private final Integer width;

    private Image(final Builder builder) {
        super(builder);
        this.url = builder.url;
        this.height = builder.height;
        this.width = builder.width;
    }

    public String getUrl() {return url;}
    public Integer getHeight() {return height;}
    public Integer getWidth() {return width;}

    @Override
    public String toString() {
        return "Image:\n" +
                "\tURL: " + url + ", " +
                "\tHeight: " + height + ", " +
                "\tWidth: " + width;
    }

    @Override
    public Builder builder() {
        return null;
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private String url;
        private Integer height;
        private Integer width;

        public Builder() {
            super();
        }

        public Builder setUrl(String url) {
            this.url = url;
            return this;
        }

        public Builder setHeight(Integer height) {
            this.height = height;
            return this;
        }

        public Builder setWidth(Integer width) {
            this.width = width;
            return this;
        }

        @Override
        public Image build() {
            return new Image(this);
        }
    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Image> {

        public JsonParser() {
            super();
        }

        @Override
        public Image createModelObject(JsonObject jsonObject) {
            if (jsonObject == null || jsonObject.isJsonNull()) return null;

            return new Builder()
                    .setUrl(
                            hasAndNotNull(jsonObject, "url")
                                    ? jsonObject.get("url").getAsString()
                                    : null)
                    .setHeight(
                            hasAndNotNull(jsonObject, "height")
                                    ? jsonObject.get("height").getAsInt()
                                    : null)
                    .setWidth(
                            hasAndNotNull(jsonObject, "width")
                                    ? jsonObject.get("width").getAsInt()
                                    : null)
                    .build();
        }

        @Override
        public Image[] createModelObjectArray(JsonArray jsonArray) {
            Image[] array = new Image[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }
}
