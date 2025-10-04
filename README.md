# Java Http Server
A simple HTTP server implemented in Java to demonstrate how web servers handle requests and responses at a low level.
It uses the built-in com.sun.net.httpserver.HttpServer class and supports multiple routes, GET and POST methods, and basic JSON responses.

## 🚀 Features

- Pure Java — no dependencies
- Handles multiple endpoints (e.g., /, /hello, /time)
- Sends plain text or JSON responses
- Easy to extend for learning REST basics

## 🧑‍💻 How to Run
```
javac SimpleHttpServer.java
java SimpleHttpServer
```
Then visit: http://localhost:2000

## 🛠️ Future Enhancements

- Add POST request handling
- Parse query parameters
- Serve static HTML files
- Convert into a REST API using Spring Boot
