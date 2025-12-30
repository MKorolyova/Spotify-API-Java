package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;

/**
 * @author Maryna Korolova rpg461
 * Represents a detailed Spotify Show object.
 * Contains information such as ID, name, type, publisher, episodes, media type, images,
 * description, languages, and total number of episodes.
 * Extends {@link AbstractModelObjectSpotify} to provide shared model functionality.
 */
public class Show extends AbstractModelObjectSpotify {

    private final String id;
    private final String name;
    private final ModelObjectTypes type;

    private final Paging<Episode> episodes;
    private final String publisher;
    private final Integer totalEpisodes;
    private final String mediaType; //show type can be anything, some kind of description
    private final Image[] img;

    private final String description;
    private final String languages;


    private Show(final Builder builder) {
        super(builder);
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;

        this.episodes = builder.episodes;
        this.publisher = builder.publisher;
        this.totalEpisodes = builder.totalEpisodes;
        this.mediaType = builder.mediaType;
        this.img = builder.img;

        this.description = builder.description;
        this.languages = builder.languages;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public ModelObjectTypes getType() {return type;}

    public Paging<Episode> getEpisodes() {return episodes;}
    public String getPublisher() {return publisher;}
    public Integer getTotalEpisodes() {return totalEpisodes;}
    public String getMediaType() {return mediaType;}
    public Image[] getImage() {return img;}

    public String getDescription() {return description;}
    public String getLanguages() {return languages;}

    @Override
    public String toString() {
        return "Show:\n" +
                "\tId: " + id + ", " +
                "\tName: " + name + ", " +
                "\tType: " + type + ", " +

                "\tEpisodes: " +  episodes + ", " +
                "\tPublisher: " + publisher + ", " +
                "\tTotal Episodes: " + totalEpisodes + ", " +
                "\tMedia Type: " + mediaType + ", " +
                "\tImage: " + Arrays.toString(img) + ", " +

                "\tDescription: " + description + ", " +
                "\tLanguages: " + languages;
    }


    @Override
    public Builder builder() {
        return new Builder();
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {

        private  String id;
        private  String name;
        private  ModelObjectTypes type;

        private  Paging<Episode> episodes;
        private  String publisher;
        private  Integer totalEpisodes;
        private  String mediaType;
        private  Image[] img;

        private  String description;
        private  String languages;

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

        public Builder setEpisodes(Paging<Episode> episodes) {
            this.episodes = episodes;
            return this;
        }

        public Builder setPublisher(String publisher) {
            this.publisher = publisher;
            return this;
        }

        public Builder setTotalEpisodes(Integer totalEpisodes) {
            this.totalEpisodes = totalEpisodes;
            return this;
        }

        public Builder setMediaType(String mediaType) {
            this.mediaType = mediaType;
            return this;
        }

        public Builder setImage(Image[] img) {
            this.img = img;
            return this;
        }

        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder setLanguages(String languages) {
            this.languages = languages;
            return this;
        }

        @Override
        public Show build() {
            return new Show(this);
        }

    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Show> {

        public JsonParser() {
            super();
        }

        public Show createModelObject(JsonObject jsonObject) {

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
                    .setEpisodes(
                            hasAndNotNull(jsonObject, "episodes")
                                    ? new Paging.JsonParser<Episode>(new Episode.JsonParser()).createModelObject(
                                    jsonObject.getAsJsonObject("episodes"))
                                    : null)
                    .setPublisher(
                            hasAndNotNull(jsonObject, "publisher")
                                    ? jsonObject.get("publisher").getAsString()
                                    : null)
                    .setTotalEpisodes(
                            hasAndNotNull(jsonObject, "total_episodes")
                                    ? jsonObject.get("total_episodes").getAsInt()
                                    : null)
                    .setMediaType(
                            hasAndNotNull(jsonObject, "media_type")
                                    ? jsonObject.get("media_type").getAsString()
                                    :null)
                    .setImage(
                            hasAndNotNull(jsonObject, "img")
                                    ? new Image.JsonParser().createModelObjectArray(
                                    jsonObject.getAsJsonArray("img"))
                                    : null)
                    .setDescription(
                            hasAndNotNull(jsonObject, "description")
                                    ? jsonObject.get("description").getAsString()
                                    : null)
                    .setLanguages(
                            hasAndNotNull(jsonObject, "languages")
                                    ? jsonObject.get("languages").getAsString()
                                    :  null)
                    .build();
        }

        @Override
        public Show[] createModelObjectArray(JsonArray jsonArray) {
            Show[] array = new Show[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }

    }
}
