package org.example.SpotifyAPI.models.modelObjects.credentials;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

/**
 * @author Maryna Korolova rpg461
 * Represents Spotify API application credentials obtained via the Client Credentials Flow.
 * Contains the access token, token type, expiration duration, and absolute expiration time.
 * This class is immutable and can be constructed using the {@link Builder}.
 * Use {@link JsonParser} to parse JSON responses into {@link ApplicationCredentials} instances.
 */
public class ApplicationCredentials extends AbstractModelObjectSpotify {

    private final String accessToken;
    private final String tokenType;
    private final Integer expiresIn;
    private final Long expirationTime;

    private ApplicationCredentials(final Builder builder) {
        super(builder);

        this.accessToken = builder.accessToken;
        this.tokenType = builder.tokenType;
        this.expiresIn = builder.expiresIn;
        this.expirationTime = builder.expirationTime;
    }

    public String getAccessToken() {return accessToken;}
    public String getTokenType() {return tokenType;}
    public Integer getExpiresIn() {return expiresIn;}
    public Long getExpirationTime() {return expirationTime;}

    @Override
    public String toString() {
        return "Application Credentials:\n" +
                "\tAccess Token: " + accessToken + ", " +
                "\tToken Type: " + tokenType + ", " +
                "\tExpires In: " + expiresIn;
    }

    @Override
    public Builder builder() {
        return new Builder();
    }

    public static final class Builder extends AbstractModelObjectSpotify.Builder {
        private String accessToken;
        private String tokenType;
        private Integer expiresIn;
        private Long expirationTime;


        public Builder() {
            super();
        }

        public Builder setAccessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public Builder setTokenType(String tokenType) {
            this.tokenType = tokenType;
            return this;
        }

        public Builder setExpiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }

        public Builder setExpirationTime(Integer expiresIn){
            this.expirationTime = System.currentTimeMillis();
            if (expiresIn != null) this.expirationTime = System.currentTimeMillis() + ( expiresIn * 1000L);;
            return this;
        }

        @Override
        public ApplicationCredentials build() {
            return new ApplicationCredentials(this);
        }
    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<ApplicationCredentials> {

        public JsonParser() {
            super();
        }

        public ApplicationCredentials createModelObject(JsonObject jsonObject) {

            if (jsonObject == null || jsonObject.isJsonNull()) return null;

            return new Builder()
                    .setAccessToken(
                            hasAndNotNull(jsonObject, "access_token")
                                    ? jsonObject.get("access_token").getAsString()
                                    : null)
                    .setTokenType(
                            hasAndNotNull(jsonObject, "token_type")
                                    ? jsonObject.get("token_type").getAsString()
                                    : null)
                    .setExpiresIn(
                            hasAndNotNull(jsonObject, "expires_in")
                                    ? jsonObject.get("expires_in").getAsInt()
                                    : null)
                    .setExpirationTime(
                            hasAndNotNull(jsonObject, "expires_in")
                                    ? jsonObject.get("expires_in").getAsInt()
                                    : null)
                    .build();
        }

        @Override
        public ApplicationCredentials[] createModelObjectArray(JsonArray jsonArray) {
            return new ApplicationCredentials[0];
        }
    }

}

