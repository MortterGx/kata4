package software.ulpgc.katas;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.javalin.Javalin;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class TaskWebAppTest {
    private Javalin app;
    private HttpClient client;
    private String baseUrl;

    @BeforeEach
    void setUp() {
        var service = new TaskService(new InMemoryTaskRepository());
        service.create("Inicial", false);
        app = new TaskWebApp(service).createApp().start(0);
        baseUrl = "http://127.0.0.1:" + app.port();
        client = HttpClient.newHttpClient();
    }

    @AfterEach
    void tearDown() {
        if (app != null) {
            app.stop();
        }
    }

    @Test
    void getListAndSingleTaskReturn200AndJson() throws Exception {
        var listResp = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas")).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(200, listResp.statusCode());
        assertTrue(listResp.headers().firstValue("Content-Type").orElse("").contains("application/json"));
        JsonArray arr = JsonParser.parseString(listResp.body()).getAsJsonArray();
        assertEquals(1, arr.size());

        var oneResp = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas/1")).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(200, oneResp.statusCode());
        assertEquals("Inicial", JsonParser.parseString(oneResp.body()).getAsJsonObject().get("title").getAsString());
    }

    @Test
    void postAndPutPersistChanges() throws Exception {
        var postResp = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString("{\"title\":\"Nueva\",\"done\":false}"))
                        .build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(201, postResp.statusCode());
        JsonObject created = JsonParser.parseString(postResp.body()).getAsJsonObject();
        int id = created.get("id").getAsInt();
        assertEquals("Nueva", created.get("title").getAsString());

        var putResp = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas/" + id))
                        .header("Content-Type", "application/json")
                        .PUT(HttpRequest.BodyPublishers.ofString("{\"title\":\"Actualizada\",\"done\":true}"))
                        .build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(200, putResp.statusCode());
        JsonObject updated = JsonParser.parseString(putResp.body()).getAsJsonObject();
        assertEquals("Actualizada", updated.get("title").getAsString());
        assertTrue(updated.get("done").getAsBoolean());
    }

    @Test
    void returns400And404ForInvalidOrMissingRequests() throws Exception {
        var badId = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas/abc")).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(400, badId.statusCode());

        var badJson = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas"))
                        .POST(HttpRequest.BodyPublishers.ofString("{broken"))
                        .build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(400, badJson.statusCode());

        var emptyTitle = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas"))
                        .POST(HttpRequest.BodyPublishers.ofString("{\"title\":\"  \",\"done\":false}"))
                        .build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(400, emptyTitle.statusCode());

        var missing = client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + "/tareas/999")).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        assertEquals(404, missing.statusCode());
    }
}
