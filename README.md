# Kata 4 · Servicio web con Javalin

Servicio web REST pequeño implementado con Javalin y Gson para gestionar tareas, separando el dominio y los casos de uso del adaptador HTTP.

## Objetivo

- Publicar operaciones CRUD sencillas mediante rutas HTTP en Javalin.
- Leer parámetros de ruta y cuerpo JSON con Gson.
- Validar las entradas y responder con códigos HTTP adecuados (`200`, `201`, `400`, `404`) y cabecera `application/json`.
- Mantener el modelo (`Task`), el puerto (`TaskRepository`) y el caso de uso (`TaskService`) libres de Javalin y Gson.

## Entorno y dependencias

- JDK 17 (`ms-17`).
- Maven 3.9 o compatible.
- `io.javalin:javalin:6.4.0` (compatible con JDK 17)
- `org.slf4j:slf4j-simple:2.0.16`
- `com.google.code.gson:gson:2.14.0`
- `org.junit.jupiter:junit-jupiter:5.11.4` (scope `test`)

## Compilar y ejecutar

```powershell
mvn clean test
mvn exec:java
mvn exec:java -Dexec.args="8080"
```

Puerto por defecto: `7070`. Clase principal: `software.ulpgc.katas.Main`.

## Contrato HTTP y ejemplos reproducibles

| Método | Ruta | Entrada | Estado éxito | Errores |
|---|---|---|---|---|
| `GET` | `/tareas` | — | `200` array JSON | — |
| `GET` | `/tareas/{id}` | `id` entero positivo | `200` objeto JSON | `400` id inválido, `404` no existe |
| `POST` | `/tareas` | `{"title":"...","done":false}` | `201` objeto creado | `400` JSON/título inválido |
| `PUT` | `/tareas/{id}` | `{"title":"...","done":true}` | `200` objeto actualizado | `400` inválido, `404` no existe |

Ejemplos en PowerShell:

```powershell
Invoke-RestMethod http://127.0.0.1:7070/tareas
Invoke-RestMethod -Method Post -Uri http://127.0.0.1:7070/tareas -ContentType application/json -Body '{"title":"Estudiar Javalin","done":false}'
Invoke-RestMethod -Method Put -Uri http://127.0.0.1:7070/tareas/3 -ContentType application/json -Body '{"title":"Javalin verificado","done":true}'
```

Respuesta ejemplo (`POST /tareas`, `201 Created`):

```json
{"id":3,"title":"Estudiar Javalin","done":false}
```

## Estructura

- `src/main/java/software/ulpgc/katas/Task.java` — modelo de dominio.
- `src/main/java/software/ulpgc/katas/TaskRepository.java` — puerto de almacenamiento.
- `src/main/java/software/ulpgc/katas/InMemoryTaskRepository.java` — adaptador en memoria.
- `src/main/java/software/ulpgc/katas/TaskService.java` — casos de uso y validaciones (sin Javalin ni Gson).
- `src/main/java/software/ulpgc/katas/TaskWebApp.java` — adaptador HTTP Javalin + Gson.
- `src/main/java/software/ulpgc/katas/Main.java` — arranque del servidor.
- `src/test/java/software/ulpgc/katas/TaskServiceTest.java` — pruebas unitarias del caso de uso.
- `src/test/java/software/ulpgc/katas/TaskWebAppTest.java` — pruebas HTTP (200, 201, 400, 404).

## Verificación

- `mvn clean test` ejecuta las pruebas del caso de uso sin servidor y las pruebas HTTP reales contra Javalin en un puerto efímero.

## Repeticiones

- Pendiente registrar las tres repeticiones personales en sesiones separadas.

## Vídeo

- Pendiente de grabar y enlazar (máximo 7 minutos).
