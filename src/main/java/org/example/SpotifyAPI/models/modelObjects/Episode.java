package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.enums.ModelObjectTypes;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;


/**
 * @author Maryna Korolova rpg461
 * Represents an episode of a Spotify show.
 * Contains information such as its name, publisher, associated show, playability, description, languages, and release date.
 * This class is immutable and can be constructed using the {@link Builder}.
 * It also provides a {@link JsonParser} for parsing JSON responses into {@link Episode} instances.
 */
public class Episode extends AbstractModelObjectSpotify {

    private final String id;
    private final String name;
    private final ModelObjectTypes type;

    private final Boolean isPlayable;
    private final ShowSimplified show;
    private final String publisher;

    private final String description;
    private final String[] languages;
    private final String releaseDate;


    private Episode(final Builder builder) {
        super(builder);
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;

        this.isPlayable = builder.isPlayable;
        this.show = builder.show;
        this.publisher = builder.publisher;

        this.languages = builder.languages;
        this.releaseDate = builder.releaseDate;
        this.description = builder.description;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public ModelObjectTypes getType() {return type;}

    public Boolean getPlayable() {return isPlayable;}
    public ShowSimplified getShow() {return show;}
    public String getPublisher() {return publisher;}

    public String getDescription() {return description;}
    public String[] getLanguages() {return languages;}
    public String getReleaseDate() {return releaseDate;}


    @Override
    public String toString() {
        return "EpisodeSimplified:\n" +
                "\tId: " + this.id + ", " +
                "\tName: " + this.name + ", " +
                "\tType: " + this.type + ", " +

                "\tPlayable: " + this.isPlayable + ", " +
                "\tShow: " + this.show + ", " +
                "\tPublisher: " + this.publisher + ", " +

                "\tDescription: " + this.description + ", " +
                "\tLanguages: " + Arrays.toString(this.languages) + ", " +
                "\tReleaseDate: " + this.releaseDate;
    }

    @Override
    public Builder builder() {
        return null;
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {

        private String id;
        private String name;
        private ModelObjectTypes type;

        private Boolean isPlayable;
        private ShowSimplified show;
        private String publisher;

        private String description;
        private String[] languages;
        private String releaseDate;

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

        public Builder setType(ModelObjectTypes type) {
            this.type = type;
            return this;
        }

        public Builder setPlayable(Boolean playable) {
            isPlayable = playable;
            return this;
        }

        public Builder setShow(ShowSimplified show) {
            this.show = show;
            return this;
        }

        public Builder setPublisher(String publisher) {
            this.publisher = publisher;
            return this;
        }

        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder setLanguages(String... languages) {
            this.languages = languages;
            return this;
        }

        public Builder setReleaseDate(String releaseDate) {
            this.releaseDate = releaseDate;
            return this;
        }

        @Override
        public Episode build() {
            return new Episode(this);
        }
    }


    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<Episode> {

        public JsonParser() {
            super();
        }

        @Override
        public Episode createModelObject(JsonObject jsonObject) {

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
                    .setPlayable(
                            hasAndNotNull(jsonObject, "is_playable")
                                    ? jsonObject.get("is_playable").getAsBoolean()
                                    : null)
                    .setShow(
                            hasAndNotNull(jsonObject, "show")
                                    ? new ShowSimplified.JsonParser().createModelObject(
                                    jsonObject.getAsJsonObject("show"))
                                    :null)
                    .setPublisher(
                            hasAndNotNull(jsonObject, "publisher")
                                    ? jsonObject.get("publisher").getAsString()
                                    : null)
                    .setDescription(
                            hasAndNotNull(jsonObject, "description")
                                    ? jsonObject.get("description").getAsString()
                                    : null)
                    .setLanguages(
                            hasAndNotNull(jsonObject, "languages")
                                    ? new Gson().fromJson(
                                    jsonObject.getAsJsonArray("languages"), String[].class)
                                    : null)
                    .setReleaseDate(
                            hasAndNotNull(jsonObject, "release_date")
                                    ? jsonObject.get("release_date").getAsString()
                                    : null)
                    .build();
        }

        @Override
        public Episode[] createModelObjectArray(JsonArray jsonArray) {
            Episode[] array = new Episode[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }

}
