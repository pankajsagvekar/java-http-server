# My Java HTTP Server

A lightweight HTTP server implemented in Java to demonstrate how web servers handle requests and responses at a low level.  
It uses the built-in `com.sun.net.httpserver.HttpServer` class and supports multiple routes, 404 handling, and terminal logging similar to Spring Boot.  

## 🚀 Features

- Pure Java — no external dependencies  
- Modular design: separate handler classes for each endpoint  
- Handles multiple endpoints:  
  - `/` → Home page  
  - `/hello` → Greeting message  
- Returns **404 Not Found** for invalid endpoints  
- Logs requests, responses, warnings, and errors to the terminal  
- Easy to extend for learning REST basics  

## 🧑‍💻 How to Run

1. Compile the server and handlers:  
```bash
javac MyHttpServer.java handlers/*.java
```

2. Run the server:  
```bash
java MyHttpServer
```

3. Open your browser or API client:  
- [http://localhost:2000/](http://localhost:2000/) → Home page  
- [http://localhost:2000/hello](http://localhost:2000/hello) → Greeting  
- Any other path → 404 Not Found  

## 🛠️ Project Structure

```
MyHttpServer/
│
├── MyHttpServer.java
├── ServerLogger.java
└── handlers/
    ├── RootHandler.java
    ├── HelloHandler.java
    └── NotFoundHandler.java
```

## 🛠️ Future Enhancements

- Add POST request handling  
- Parse query parameters (e.g., `/hello?name=John`)  
- Serve static HTML files  
- Improve logging format with timestamps and levels  
- Convert into a full REST API using Spring Boot  