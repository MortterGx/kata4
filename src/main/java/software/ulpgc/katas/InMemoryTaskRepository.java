package software.ulpgc.katas;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryTaskRepository implements TaskRepository {
    private final ConcurrentHashMap<Integer, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicInteger sequence = new AtomicInteger(0);

    @Override
    public List<Task> findAll() {
        return tasks.values().stream()
                .sorted(Comparator.comparingInt(Task::id))
                .toList();
    }

    @Override
    public Optional<Task> findById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public Task save(String title, boolean done) {
        int id = sequence.incrementAndGet();
        Task task = new Task(id, title, done);
        tasks.put(id, task);
        return task;
    }

    @Override
    public Optional<Task> replace(int id, String title, boolean done) {
        if (!tasks.containsKey(id)) {
            return Optional.empty();
        }
        Task updated = new Task(id, title, done);
        tasks.put(id, updated);
        return Optional.of(updated);
    }
}
