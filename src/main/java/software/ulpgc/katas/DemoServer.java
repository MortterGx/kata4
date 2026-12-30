package software.ulpgc.katas;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class DemoServer {
    public static HttpServer start(int port) throws java.io.IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/users/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            boolean found = path.equals("/users/1") && exchange.getRequestMethod().equals("GET");
            byte[] body = (found ? "{\"id\":1,\"name\":\"Lucía\",\"city\":\"Las Palmas\"}" : "{\"error\":\"No encontrado\"}")
                    .getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(found ? 200 : 404, body.length);
            try (var out = exchange.getResponseBody()) { out.write(body); }
        });
        server.start();
        return server;
    }
    public static void main(String[] args) throws Exception {
        int port = args.length == 0 ? 8080 : Integer.parseInt(args[0]);
        start(port);
        System.out.println("Servicio local en http://127.0.0.1:" + port + "/users/1");
    }
}
