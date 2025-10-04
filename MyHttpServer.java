import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import handlers.RootHandler;
import handlers.HelloHandler;
import handlers.NotFoundHandler;

public class MyHttpServer {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(new InetSocketAddress(2000), 0);

        // Register valid routes
        server.createContext("/", new RouterHandler());

        server.start();
        System.out.println("Server started on : http://localhost:2000");
    }

    // RouterHandler routes requests to the correct handler or 404
    static class RouterHandler implements HttpHandler {
    private final RootHandler rootHandler = new RootHandler();
    private final HelloHandler helloHandler = new HelloHandler();
    private final NotFoundHandler notFoundHandler = new NotFoundHandler();

    public void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        // Log incoming request
        ServerLogger.info("Incoming request: " + method + " " + path);

        try {
            switch (path) {
                case "/":
                    rootHandler.handle(exchange);
                    break;
                case "/hello":
                    helloHandler.handle(exchange);
                    break;
                default:
                    notFoundHandler.handle(exchange);
                    ServerLogger.warn("Invalid endpoint accessed: " + path);
            }
        } catch (Exception e) {
            ServerLogger.error("Failed to handle request: " + e.getMessage());
            String response = "500 Internal Server Error";
            exchange.sendResponseHeaders(500, response.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }
}

}
