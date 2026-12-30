package software.ulpgc.katas;

public class Main {
    public static void main(String[] args) {
        int port = args.length >= 1 ? Integer.parseInt(args[0]) : 7070;
        var repository = new InMemoryTaskRepository();
        var service = new TaskService(repository);
        service.create("Preparar kata4", false);
        service.create("Probar rutas HTTP", false);

        var app = new TaskWebApp(service).createApp();
        app.start(port);
        System.out.println("Servicio de tareas escuchando en http://127.0.0.1:" + port + "/tareas");
    }
}
