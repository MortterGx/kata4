# Kata 4 · Cliente HTTP

Consultar un servicio HTTP de usuarios y convertir su respuesta a un objeto Java.

## Entorno

JDK 17 y Maven 3.9 o compatible. Abre `pom.xml` en IntelliJ IDEA y selecciona JDK 17.

## Compilar y ejecutar

```powershell
mvn clean test
mvn exec:java
```

La clase de entrada es `software.ulpgc.katas.Main`.

## Ejecución
En una terminal inicia el servicio local con `mvn exec:java -Dexec.mainClass=software.ulpgc.katas.DemoServer`.
En otra ejecuta `mvn exec:java`. El cliente acepta URL base e identificador, por ejemplo
`mvn exec:java -Dexec.args="http://127.0.0.1:8080/ 1"`.
GET /users/1 devuelve un usuario y otros identificadores devuelven 404.
Una URL no disponible o un JSON incompleto producen un mensaje de error.

## Estructura

- `src/main/java` contiene `DemoServer`, `HttpUserService`, `Main`, `User`, `UserMapper`, `UserService`.
- `src/main/resources` contiene los datos de ejemplo cuando se necesitan.
- `src/test/java` contiene las pruebas JUnit.

## Repeticiones

`repeticiones/01` y `repeticiones/02` son proyectos Maven independientes.
La versión final está en la raíz. Las variantes se prepararon con asistencia.
Para verificar una variante, entra en su carpeta y ejecuta `mvn clean test`.

## Verificación

La versión raíz pasó 2 pruebas con JDK 17. También se verificaron las dos variantes.

## Vídeo

Pendiente de grabar y enlazar un vídeo propio de hasta 7 minutos.
