package software.ulpgc.katas;

import java.net.URI;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            URI base = URI.create(args.length > 0 ? args[0] : "http://127.0.0.1:8080/");
            int id = args.length > 1 ? Integer.parseInt(args[1]) : 1;
            UserService service = new HttpUserService(base);
            service.find(id).ifPresentOrElse(
                    user -> System.out.printf("%s (%d), %s%n", user.name(), user.id(), user.city()),
                    () -> System.out.println("Usuario no encontrado"));
        } catch (IllegalArgumentException | IOException e) {
            System.err.println("No se pudo consultar el servicio: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Consulta interrumpida");
        }
    }
}
