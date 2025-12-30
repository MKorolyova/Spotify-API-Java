package org.example.SpotifyAPI.models.modelObjects.credentials;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.SpotifyAPI.models.AbstractModelObjectSpotify;

/**
 * @author Maryna Korolova rpg461
 * Represents Spotify API client credentials obtained via authorization.
 * Contains the access token, token type, expiration time, refresh token, and scope.
 * This class is immutable and can be constructed using the {@link Builder}.
 * Use {@link JsonParser} to parse JSON responses into {@link ClientCredentials} instances.
 */
public class ClientCredentials extends AbstractModelObjectSpotify {

    private final String accessToken;
    private final String tokenType;
    private final Integer expiresIn;
    private final Long expirationTime;

    private final String refreshToken;
    private final String scope;

    private ClientCredentials(final Builder builder) {
        super(builder);

        this.accessToken = builder.accessToken;
        this.tokenType = builder.tokenType;
        this.expiresIn = builder.expiresIn;
        this.expirationTime = builder.expirationTime;

        this.refreshToken = builder.refreshToken;
        this.scope = builder.scope;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public Integer getExpiresIn() {
        return expiresIn;
    }

    public Long getExpirationTime() {return expirationTime;}

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getScope() {
        return scope;
    }

    @Override
    public String toString() {
        return "AuthorizationCredentials:\n" +
                "\nAccessToken: " + accessToken + ", " +
                "\tTokenType: " + tokenType + ", " +
                "\tExpires In: " + expiresIn + ", " +
                "\tRefresh Token: " + refreshToken + ", " +
                "\tScope: " + scope;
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

        private String refreshToken;
        private String scope;

        public Builder() {
            super();
        }

        public Builder setAccessToken(final String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public Builder setTokenType(final String tokenType) {
            this.tokenType = tokenType;
            return this;
        }

        public Builder setExpiresIn(final Integer expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }

        public Builder setExpirationTime(Integer expiresIn){
            this.expirationTime = System.currentTimeMillis();
            if (expiresIn != null) this.expirationTime = System.currentTimeMillis() + ( expiresIn * 1000L);;
            return this;
        }

        public Builder setRefreshToken(final String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        public Builder setScope(final String scope) {
            this.scope = scope;
            return this;
        }

        @Override
        public ClientCredentials build() {
            return new ClientCredentials(this);
        }
    }

    public static final class JsonParser extends AbstractModelObjectSpotify.JsonParser<ClientCredentials> {

        public JsonParser() {
            super();
        }

        public ClientCredentials createModelObject(JsonObject jsonObject) {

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
                    .setRefreshToken(
                            hasAndNotNull(jsonObject, "refresh_token")
                                    ? jsonObject.get("refresh_token").getAsString()
                                    : null)
                    .setScope(
                            hasAndNotNull(jsonObject, "scope")
                                    ? jsonObject.get("scope").getAsString()
                                    : null)
                    .build();
        }

        @Override
        public ClientCredentials[] createModelObjectArray(JsonArray jsonArray) {
            return new ClientCredentials[0];
        }
    }
}

