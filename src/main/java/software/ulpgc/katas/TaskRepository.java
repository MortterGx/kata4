package software.ulpgc.katas;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    List<Task> findAll();
    Optional<Task> findById(int id);
    Task save(String title, boolean done);
    Optional<Task> replace(int id, String title, boolean done);
}
