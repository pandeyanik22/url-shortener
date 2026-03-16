# URL Shortener Service

A scalable backend service that converts long URLs into short, shareable links.
The service also tracks link usage, supports custom short URLs, and allows expiration of links.

This project demonstrates backend engineering concepts such as REST API design, layered architecture, database persistence, and containerization using Docker.

---

## Features

* Shorten long URLs into compact links
* Redirect users to the original URL
* Custom short URLs
* URL expiration support
* Click analytics (total clicks and last accessed time)
* Docker containerization
* RESTful API architecture

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Maven
* Docker

---

## Project Architecture

The application follows a layered architecture:

Client → Controller → Service → Repository → Database

**Controller Layer**
Handles incoming HTTP requests.

**Service Layer**
Contains business logic for generating short URLs, handling expiry checks, and analytics updates.

**Repository Layer**
Handles database interactions using Spring Data JPA.

**Database**
Stores original URLs, short codes, and analytics information.

---

## Database Schema

| Field        | Description                           |
| ------------ | ------------------------------------- |
| id           | Primary key                           |
| originalUrl  | Long URL provided by the user         |
| shortCode    | Generated short identifier            |
| createdAt    | URL creation timestamp                |
| expiryDate   | Optional expiration timestamp         |
| clickCount   | Number of times the link was accessed |
| lastAccessed | Timestamp of last access              |

---

## API Endpoints

### Create Short URL

POST `/api/shorten`

Request body:

```json
{
  "originalUrl": "https://google.com",
  "customCode": "google",
  "expiryHours": 24
}
```

Response:

```json
{
  "shortUrl": "http://localhost:8080/api/google"
}
```

---

### Redirect to Original URL

GET `/api/{shortCode}`

Example:

```
http://localhost:8080/api/google
```

Redirects to the original URL.

---

### Get Analytics

GET `/api/analytics/{shortCode}`

Example response:

```json
{
  "clickCount": 10,
  "lastAccessed": "2026-03-16T12:30:00"
}
```

---

## Running the Project

### Run Locally

1. Clone the repository

```
git clone https://github.com/your-username/url-shortener.git
```

2. Build the project

```
./mvnw clean package
```

3. Run the application

```
java -jar target/url-shortener.jar
```

Server will start at:

```
http://localhost:8080
```

---

## Running with Docker

Build the Docker image

```
docker build -t url-shortener .
```

Run the container

```
docker run -p 8080:8080 url-shortener
```

---

## Example Workflow

1. Send a POST request to `/api/shorten` with a long URL
2. The service generates a unique short code
3. The URL is stored in the database
4. When a user visits the short URL, the service:

   * retrieves the original URL
   * checks expiration
   * updates analytics
   * redirects the user

---

## Future Improvements

* Redis caching for faster redirects
* Rate limiting for abuse prevention
* User authentication
* URL metadata preview
* Distributed analytics processing

---

## Author

Aniket Deo Pandey

Backend Java Developer
3+ years experience with Java and Spring Boot
