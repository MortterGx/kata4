# Kata 4 · Servicio web con Javalin

Crear un servicio web pequeño con Javalin, rutas HTTP y respuestas JSON.

## Objetivo

- Publicar al menos una operación mediante una ruta HTTP de Javalin.
- Leer parámetros de ruta, consulta o cuerpo según la operación.
- Si la petición trae JSON, convertirlo a objetos Java con Gson.
- Validar los datos y devolver el estado adecuado, como 400 para entrada inválida o 404 para un recurso inexistente.
- Responder con JSON serializado con Gson e indicar `application/json`.
- Mantener el modelo y los casos de uso separados de Javalin y Gson.

## Entorno

JDK 17 y Maven 3.9 o compatible. Abre `pom.xml` en IntelliJ IDEA y selecciona JDK 17.

## Estado

Proyecto base en `develop` para preparar la kata. La base actual todavía es un cliente HTTP, así que hay que rehacerla como servicio Javalin antes de mis repeticiones personales. Aún faltan esas repeticiones, el vídeo y la verificación final desde una clonación limpia antes de pasar a `main`.

## Verificación

Pendiente para la versión oficial: petición válida por operación, estado y cuerpo JSON esperados, petición inválida con su error y comprobación del cambio si se crea o actualiza un recurso. La base anterior se probó con JDK 17 ejecutando `mvn clean test` y `mvn exec:java`.

## Vídeo

Pendiente de grabar y enlazar.
