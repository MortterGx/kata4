package software.ulpgc.katas;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import io.javalin.Javalin;
import io.javalin.http.Context;

import java.util.Map;
import java.util.NoSuchElementException;

public class TaskWebApp {
    private static final String JSON_TYPE = "application/json; charset=UTF-8";

    private record TaskPayload(String title, Boolean done) {}

    private final Gson gson = new Gson();
    private final TaskService service;

    public TaskWebApp(TaskService service) {
        this.service = service;
    }

    public Javalin createApp() {
        Javalin app = Javalin.create();

        app.get("/tareas", ctx -> sendJson(ctx, 200, service.list()));

        app.get("/tareas/{id}", ctx -> {
            int id = parseId(ctx.pathParam("id"));
            sendJson(ctx, 200, service.getById(id));
        });

        app.post("/tareas", ctx -> {
            TaskPayload payload = parsePayload(ctx.body());
            Task created = service.create(payload.title(), Boolean.TRUE.equals(payload.done()));
            sendJson(ctx, 201, created);
        });

        app.put("/tareas/{id}", ctx -> {
            int id = parseId(ctx.pathParam("id"));
            TaskPayload payload = parsePayload(ctx.body());
            Task updated = service.update(id, payload.title(), Boolean.TRUE.equals(payload.done()));
            sendJson(ctx, 200, updated);
        });

        app.exception(IllegalArgumentException.class, (e, ctx) ->
                sendJson(ctx, 400, Map.of("error", e.getMessage())));

        app.exception(NoSuchElementException.class, (e, ctx) ->
                sendJson(ctx, 404, Map.of("error", e.getMessage())));

        return app;
    }

    private int parseId(String raw) {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Identificador inválido: " + raw);
        }
    }

    private TaskPayload parsePayload(String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("El cuerpo JSON no puede estar vacío");
        }
        try {
            TaskPayload payload = gson.fromJson(body, TaskPayload.class);
            if (payload == null) {
                throw new IllegalArgumentException("El cuerpo JSON es nulo");
            }
            return payload;
        } catch (JsonParseException e) {
            throw new IllegalArgumentException("JSON inválido: " + e.getMessage());
        }
    }

    private void sendJson(Context ctx, int status, Object body) {
        ctx.status(status)
                .contentType(JSON_TYPE)
                .result(gson.toJson(body));
    }
}
