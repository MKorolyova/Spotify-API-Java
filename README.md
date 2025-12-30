# Spotify API Java

## Project Description
Spotify API Java is a Java-based client for interacting with the Spotify Web API.
The project provides a clean, extensible request–builder architecture for performing 
authenticated Spotify operations such as search. It is designed for educational and 
practical use, focusing on maintainable code structure, correct request construction, 
and ease of integration into backend
## Features
 - Retrieve Spotify information:
     - Tracks
     - Albums
     - Artists
     - Podcast Shows
     - Podcast Episodes
 - OAuth-based authentication (Application + Client tokens)
 - Search using Spotify API
 - Pagination support through a generic `Paging<T>` model
 - Hibernate ORM integration
 - Automatic Docker startup via Maven plugin (for PostgreSQL)

## Technologies Used
- Java 24
- Gson
- Hibernate ORM
- PostgreSQL
- Jersey (JAX-RS)
- JUnit 4/5 & TestNG
- Maven
- Docker Compose (optional for PostgreSQL)
- Spotify Web API


## Get Started

### Prerequisites
 - [Java 24](https://www.oracle.com/java/technologies/downloads/)
 - [Maven 3+](https://maven.apache.org/download.cgi)
 - [Docker](https://www.docker.com/)
 - [Docker Compose](https://docs.docker.com/compose/)
 - An active internet connection (Spotify API access)
 - [Credentials to authenticate with Spotify](https://developer.spotify.com/documentation/web-api)

### Run the Project

Clone the repository from GitHub:

```bash
git clone https://github.com/MKorolyova/Spotify-API-Java.git
cd Spotify-API-Java
```

Configure your Spotify credentials.
Inside the project, create an `env` package under `src/main/java/org/example/jamyaps/`:

```bash
mkdir src/main/java/org/example/jamyaps/env
```

Create a class named `httpConnection.java` inside this package:

```bash
touch src/main/java/org/example/jamyaps/env/httpConnection.java
```

Add the following fields to the class:

```java
public class httpConnection {
    public static final String TOKEN_URL = "https://accounts.spotify.com/api/token";
    public static final String BASE_URL = "https://api.spotify.com/v1";
    public static final String CLIENT_ID = "YOUR_CLIENT_ID";
    public static final String CLIENT_SECRET = "YOUR_CLIENT_SECRET";
}
```

Run the JavaFX application using Maven (Docker daemon must run before execution of this command):

```bash
mvn javafx:run
```

