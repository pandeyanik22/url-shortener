🔗 URL Shortener Service

A lightweight and efficient backend service to shorten long URLs and track their usage.
Built using Java, Spring Boot, and H2, this project focuses on simplicity, performance, and clean backend design.

📌 About the Project

This project started as an attempt to understand how services like Bitly work under the hood.
Instead of just shortening links, I wanted to build something that also handles expiry, analytics, and clean redirection logic.

The result is a small but complete backend system that:

Generates short URLs

Redirects users efficiently

Tracks usage data

Handles link expiration

⚙️ Tech Stack

Language: Java 17

Framework: Spring Boot

Database: H2 (in-memory)

ORM: Spring Data JPA

Build Tool: Maven

Containerization: Docker

🧩 How It Works

At a high level, the system follows a simple flow:

User submits a long URL

System generates a unique short code

Short URL is stored in the database

On access:

System checks expiry

Updates analytics

Redirects to original URL

The application follows a clean layered structure:

Controller → Service → Repository → Database

🚀 Features
🔗 URL Shortening

Generate short, unique links

Support for custom short codes

⏳ Expiry Handling

Configure expiration time for links

Automatically block expired URLs

📊 Analytics Tracking

Track:

Total clicks

Last accessed timestamp

Dedicated API to fetch analytics

🔁 Redirection Logic

Fast and reliable redirect flow

Atomic updates to ensure data consistency

🔗 Sample APIs
POST /api/shorten
GET  /{shortCode}
GET  /api/analytics/{shortCode}
🏗️ Design Decisions

Used H2 database for quick setup and testing

Kept schema simple but flexible for scaling

Designed APIs following REST principles

Ensured separation of concerns for maintainability

📦 How to Run

Clone the repository

git clone https://github.com/your-username/url-shortener.git

Navigate to project folder

cd url-shortener

Run the application

mvn spring-boot:run

Access H2 console (optional)

http://localhost:8080/h2-console
📈 Future Improvements

Move to production DB (MySQL / PostgreSQL)

Add caching layer (Redis) for faster redirects

Implement rate limiting

Add authentication (JWT)

Generate QR codes for short URLs

👨‍💻 Author

Aniket Deo Pandey
Backend Java Developer
