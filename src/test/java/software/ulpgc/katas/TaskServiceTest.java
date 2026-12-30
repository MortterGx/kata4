package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    @Test
    void createsListsAndUpdatesTasksWithoutServer() {
        var service = new TaskService(new InMemoryTaskRepository());
        Task created = service.create("  Escribir tests  ", false);
        assertEquals(1, created.id());
        assertEquals("Escribir tests", created.title());
        assertFalse(created.done());

        Task updated = service.update(created.id(), "Tests en verde", true);
        assertEquals("Tests en verde", updated.title());
        assertTrue(updated.done());
        assertEquals(1, service.list().size());
    }

    @Test
    void validatesTitleAndId() {
        var service = new TaskService(new InMemoryTaskRepository());
        assertThrows(IllegalArgumentException.class, () -> service.create("   ", false));
        assertThrows(IllegalArgumentException.class, () -> service.getById(0));
        assertThrows(NoSuchElementException.class, () -> service.getById(99));
        assertThrows(NoSuchElementException.class, () -> service.update(99, "Otra", true));
    }
}
