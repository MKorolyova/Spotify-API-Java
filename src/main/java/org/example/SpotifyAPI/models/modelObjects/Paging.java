package org.example.SpotifyAPI.models.modelObjects;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

import java.util.Arrays;

/**
 * @author Maryna Korolova rpg461
 * Represents a paginated collection of Spotify objects.
 * This class can wrap any type of items (Tracks, Albums, Shows, etc.).
 * @param <T> the type of the items in the paging object
 */
public class Paging<T> extends AbstractModelObjectSpotify {

    private final String href;
    private final T[] items;
    private final Integer total;
    private final Integer limit;
    private final Integer offset;
    private final String next;
    private final String previous;

    private Paging(final Builder<T> builder) {
        super(builder);
        this.href = builder.href;
        this.items = builder.items;
        this.total = builder.total;
        this.limit = builder.limit;
        this.offset = builder.offset;
        this.next = builder.next;
        this.previous = builder.previous;
    }

    public String getHref() {return href;}
    public T[] getItems() {return items;}
    public Integer getTotal() {return total;}
    public Integer getLimit() {return limit;}
    public Integer getOffset() {return offset;}
    public String getNext() {return next;}
    public String getPrevious() {return previous;}

    @Override
    public String toString() {
        return "Paging:\n" +
                "\tHref: " + this.href + ", " +
                "\tItems: " + Arrays.toString(this.items) + ", " +
                "\tTotal: " + total + ", " +
                "\tLimit: " + this.limit + ", " +
                "\tOffset: " + offset + ", " +
                "\tNext: " + this.next + ", " +
                "\tPrevious: " + previous;
    }

    @Override
    public Builder<T> builder() {
        return new Builder<>();
    }

    public static final class Builder<T> extends AbstractModelObjectSpotify.Builder {

        private String href;
        private T[] items;
        private Integer total;
        private Integer limit;
        private Integer offset;
        private String next;
        private String previous;

        public Builder() {
            super();
        }

        public Builder<T> setHref(String href) {
            this.href = href;
            return this;
        }

        public Builder<T> setItems(T[] items) {
            this.items = items;
            return this;
        }

        public Builder<T> setTotal(Integer total) {
            this.total = total;
            return this;
        }

        public Builder<T> setLimit(Integer limit) {
            this.limit = limit;
            return this;
        }

        public Builder<T> setOffset(Integer offset) {
            this.offset = offset;
            return this;
        }

        public Builder<T> setNext(String next) {
            this.next = next;
            return this;
        }

        public Builder<T> setPrevious(String previous) {
            this.previous = previous;
            return this;
        }

        @Override
        public Paging<T> build() {
            return new Paging<>(this);
        }
    }


    public static final class JsonParser<T> extends AbstractModelObjectSpotify.JsonParser<Paging<T>> {

        private final AbstractModelObjectSpotify.JsonParser<T> itemParser;

        public JsonParser(AbstractModelObjectSpotify.JsonParser<T> itemParser) {
            super();
            this.itemParser = itemParser;
        }

        public Paging<T> createModelObject(JsonObject jsonObject) {
            if (jsonObject == null || jsonObject.isJsonNull()) {
                return null;
            }

            return new Builder<T>()
                    .setHref(
                            hasAndNotNull(jsonObject, "href")
                                    ? jsonObject.get("href").getAsString()
                                    : null)
                    .setItems(
                            hasAndNotNull(jsonObject, "items")
                                    ? itemParser.createModelObjectArray(jsonObject.getAsJsonArray("items"))
                                    :null)
                    .setTotal(
                            hasAndNotNull(jsonObject, "total")
                                    ? jsonObject.get("total").getAsInt()
                                    : null)
                    .setLimit(
                            hasAndNotNull(jsonObject, "limit")
                                    ? jsonObject.get("limit").getAsInt()
                                    : null)
                    .setOffset(
                            hasAndNotNull(jsonObject, "offset")
                                    ? jsonObject.get("offset").getAsInt()
                                    : null)
                    .setNext(
                            hasAndNotNull(jsonObject, "next")
                                    ? jsonObject.get("next").getAsString()
                                    : null)
                    .setPrevious(
                            hasAndNotNull(jsonObject, "previous")
                                    ? jsonObject.get("previous").getAsString()
                                    : null)
                    .build();
        }

        @Override
        public Paging<T>[] createModelObjectArray(JsonArray jsonArray) {
            Paging<T>[] array = new Paging[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); i++) {
                array[i] = createModelObject(jsonArray.get(i).getAsJsonObject());
            }
            return array;
        }
    }
}