# URL Shortener

A simple URL shortener application built with Spring Boot.

## Features

- Shorten long URLs to short URLs
- Redirect from short URLs to original URLs
- In-memory H2 database for storage

## API Endpoints

### POST /api/shorten

Shortens a given URL.

**Request Body:**

```
{
  "originalUrl": "https://www.example.com"
}
```

**Response:**

```
{
  "shortUrl": "abc123"
}
```

### GET /{shortUrl}

Redirects to the original URL.

## Running the Application

1. Make sure you have Java 17 and Maven installed.
2. Clone the repository.
3. Navigate to the project directory.
4. Run `mvn spring-boot:run` to start the application.
5. The application will be available at `http://localhost:8080`.

## H2 Console

The H2 database console is enabled. Access it at `http://localhost:8080/h2-console` with the following credentials:

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`
