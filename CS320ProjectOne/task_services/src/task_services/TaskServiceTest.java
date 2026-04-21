package task_services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// unit tests for adding, deleting, and updating tasks
public class TaskServiceTest {

    @Test
    public void testAddTask() {
        TaskService service = new TaskService();
        Task task = new Task("123", "Homework", "Finish Java project");

        service.addTask(task);

        assertEquals(task, service.getTask("123"));
    }

    @Test
    public void testAddTaskWithDuplicateIdFails() {
        TaskService service = new TaskService();
        Task task1 = new Task("123", "Homework", "Finish Java project");
        Task task2 = new Task("123", "Chores", "Clean room");

        service.addTask(task1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addTask(task2);
        });
    }

    @Test
    public void testDeleteTask() {
        TaskService service = new TaskService();
        Task task = new Task("123", "Homework", "Finish Java project");

        service.addTask(task);
        service.deleteTask("123");

        assertNull(service.getTask("123"));
    }

    @Test
    public void testDeleteTaskWithInvalidIdFails() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteTask("999");
        });
    }

    @Test
    public void testUpdateTaskName() {
        TaskService service = new TaskService();
        Task task = new Task("123", "Homework", "Finish Java project");

        service.addTask(task);
        service.updateTaskName("123", "Math Homework");

        assertEquals("Math Homework", service.getTask("123").getName());
    }

    @Test
    public void testUpdateTaskDescription() {
        TaskService service = new TaskService();
        Task task = new Task("123", "Homework", "Finish Java project");

        service.addTask(task);
        service.updateTaskDescription("123", "Complete all Java unit tests");

        assertEquals("Complete all Java unit tests", service.getTask("123").getDescription());
    }

    @Test
    public void testUpdateTaskNameWithInvalidIdFails() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateTaskName("999", "New Name");
        });
    }

    @Test
    public void testUpdateTaskDescriptionWithInvalidIdFails() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateTaskDescription("999", "New Description");
        });
    }

    @Test
    public void testUpdateTaskNameWithInvalidNameFails() {
        TaskService service = new TaskService();
        Task task = new Task("123", "Homework", "Finish Java project");

        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateTaskName("123", "This name is way too long and will fail validation");
        });
    }
}