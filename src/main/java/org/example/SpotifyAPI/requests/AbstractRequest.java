package org.example.SpotifyAPI.requests;

import org.example.SpotifyAPI.httpManagers.HttpManager;
import org.example.SpotifyAPI.httpManagers.SpotifyHttpManager;
import org.example.env.httpConnection;

import javax.ws.rs.core.UriBuilder;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.http.HttpRequest;

/**
 * @author Maryna Korolova rpg461
 * Base abstract class for all Spotify API requests.
 * Provides shared functionality for building and executing HTTP requests.
 * @param <T> the type of the specific request subclass
 */
public abstract class AbstractRequest<T> implements Request<T> {

    /**
     * HTTP manager responsible for executing requests.
     */
    protected final HttpManager httpManager;

    /**
     * Builder used to construct HTTP requests.
     */
    protected final HttpRequest.Builder httpRequestBuilder;

    /**
     * Builder used to construct request URIs.
     */
    protected final UriBuilder httpUriBuilder;

    /**
     * Constructs an {@code AbstractRequest} from the provided builder.
     * @param builder the builder used to create this request
     */
    protected AbstractRequest(Builder<?, ?> builder) {
        this.httpManager = builder.httpManager = new SpotifyHttpManager();
        this.httpRequestBuilder = builder.httpRequestBuilder;
        this.httpUriBuilder = builder.httpUriBuilder;
    }

    /**
     * Executes the request using the configured {@link HttpManager}.
     * @return the raw response body as a string
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if the request is interrupted
     */
    @Override
    public String execute() throws IOException, InterruptedException, URISyntaxException {
        return this.httpManager.execute(this);
    }

    /**
     * Builds and returns a complete {@link HttpRequest} object.
     * @return the constructed HTTP request
     */
    public HttpRequest getHttpRequest() {
        return this.httpRequestBuilder
                .uri(this.httpUriBuilder.build())
                .build();
    }

    /**
     * Returns a string representation of the request,
     * including its URI and HTTP method.
     * @return a string with the request details
     */
    @Override
    public String toString() {
        return "AbstractRequest:\n" + getHttpRequest();
    }

    /**
     * Abstract builder class used to construct subclasses of {@link AbstractRequest}.
     * Supports method chaining and provides a flexible way to set headers, parameters, and body.
     * @param <T> the type of the request being built
     * @param <B> the type of the builder itself (for fluent chaining)
     */
    public abstract static class Builder<T extends AbstractRequest<T>, B extends Builder<T, B>> {

        /**
         * HTTP manager used to execute the request.
         */
        private HttpManager httpManager = new SpotifyHttpManager();

        /**
         * HTTP request builder used to configure headers, method, and body.
         */
        private HttpRequest.Builder httpRequestBuilder = HttpRequest.newBuilder();

        /**
         * URI builder used to create request endpoints and add query/path parameters.
         */
        private UriBuilder httpUriBuilder = UriBuilder.fromUri(httpConnection.BASE_URL);

        /**
         * Default constructor initializing base URI and HTTP components.
         */
        public Builder() {
        }

        /**
         * Sets a custom HTTP manager.
         * @param httpManager the {@link HttpManager} implementation to use
         * @return the builder instance
         */
        public B setHttpManager(HttpManager httpManager) {
            this.httpManager = httpManager;
            return self();
        }

        /**
         * Sets the base path for the URI.
         * @param basePath the base URI path
         * @return the builder instance
         */
        public B setBasePath(String basePath) {
            this.httpUriBuilder = UriBuilder.fromUri(basePath);
            return self();
        }

        /**
         * Adds a path segment to the URI.
         * @param path the path segment to add
         * @return the builder instance
         */
        public B addPath(String path) {
            this.httpUriBuilder.path(path);
            return self();
        }

        /**
         * Adds a query parameter to the URI.
         * @param key the query parameter name
         * @param value the query parameter value
         * @return the builder instance
         */
        public B addQueryParam(String key, String value) {
            this.httpUriBuilder.queryParam(key, value);
            return self();
        }

        /**
         * Resolves a path parameter in the URI template.
         * @param key the path variable name
         * @param value the value to substitute
         * @return the builder instance
         */
        public B addPathParam(String key, String value) {
            this.httpUriBuilder.resolveTemplate(key, value);
            return self();
        }

        /**
         * Adds a header to the HTTP request.
         * @param key the header name
         * @param value the header value
         * @return the builder instance
         */
        public B addHeader(String key, String value) {
            this.httpRequestBuilder.header(key, value);
            return self();
        }

        /**
         * Sets the authorization header with a Bearer token.
         * @param accessToken the OAuth access token
         * @return the builder instance
         */
        public B setAccessToken(String accessToken) {
            this.httpRequestBuilder.header("Authorization", "Bearer " + accessToken);
            return self();
        }

        /**
         * Configures the request as a GET request.
         * @return the builder instance
         */
        public B setGet() {
            this.httpRequestBuilder.GET();
            return self();
        }

        /**
         * Configures the request as a POST request with a body.
         * @param body the request body as a string
         * @return the builder instance
         */
        public B setPost(String body) {
            this.httpRequestBuilder.POST(HttpRequest.BodyPublishers.ofString(body));
            return self();
        }

        /**
         * Configures the request as a PUT request with a body.
         * @param body the request body as a string
         * @return the builder instance
         */
        public B setPut(String body) {
            this.httpRequestBuilder.PUT(HttpRequest.BodyPublishers.ofString(body));
            return self();
        }

        /**
         * Configures the request as a DELETE request.
         * @param body ignored parameter (DELETE requests typically don't send a body)
         * @return the builder instance
         */
        public B setDelete(String body) {
            this.httpRequestBuilder.DELETE();
            return self();
        }

        /**
         * Returns the current builder instance (for fluent chaining).
         * @return the builder itself
         */
        protected abstract B self();

        /**
         * Builds the final request object.
         * @return the constructed {@link AbstractRequest} subclass instance
         */
        public abstract T build();
    }
}
