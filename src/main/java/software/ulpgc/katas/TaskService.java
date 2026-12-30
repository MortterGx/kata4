package software.ulpgc.katas;

import java.util.List;
import java.util.NoSuchElementException;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> list() {
        return repository.findAll();
    }

    public Task getById(int id) {
        validateId(id);
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Tarea no encontrada: " + id));
    }

    public Task create(String title, boolean done) {
        return repository.save(validateTitle(title), done);
    }

    public Task update(int id, String title, boolean done) {
        validateId(id);
        String cleanTitle = validateTitle(title);
        return repository.replace(id, cleanTitle, done)
                .orElseThrow(() -> new NoSuchElementException("Tarea no encontrada: " + id));
    }

    private void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser positivo");
        }
    }

    private String validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        return title.strip();
    }
}
