package software.ulpgc.katas;

import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.Optional;

public class HttpUserService implements UserService {
    private final URI base;
    private final HttpClient client;
    private final UserMapper mapper = new UserMapper();
    public HttpUserService(URI base) {
        if (!"http".equals(base.getScheme()) && !"https".equals(base.getScheme()))
            throw new IllegalArgumentException("La URL debe usar HTTP o HTTPS");
        this.base = URI.create(base.toString().replaceAll("/+$", "") + "/");
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).build();
    }
    public Optional<User> find(int id) throws IOException, InterruptedException {
        if (id <= 0) throw new IllegalArgumentException("El identificador debe ser positivo");
        var request = HttpRequest.newBuilder(base.resolve("users/" + id))
                .timeout(Duration.ofSeconds(5)).GET().build();
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 404) return Optional.empty();
        if (response.statusCode() / 100 != 2) throw new IOException("Error HTTP " + response.statusCode());
        return Optional.of(mapper.parse(response.body()));
    }
}
