package task_services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// unit tests verifies task creation and field validation.
public class TaskTest {

    @Test
    public void testValidTaskCreation() {
        Task task = new Task("123", "Homework", "Finish Java project");

        assertEquals("123", task.getTaskId());
        assertEquals("Homework", task.getName());
        assertEquals("Finish Java project", task.getDescription());
    }

    @Test
    public void testTaskIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Homework", "Finish Java project");
        });
    }

    @Test
    public void testTaskIdCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Homework", "Finish Java project");
        });
    }

    @Test
    public void testNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", null, "Finish Java project");
        });
    }

    @Test
    public void testNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "ThisNameIsWayTooLongToBeValid", "Finish Java project");
        });
    }

    @Test
    public void testDescriptionCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Homework", null);
        });
    }

    @Test
    public void testDescriptionCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Homework",
                    "This description is definitely longer than fifty characters and should fail");
        });
    }

    @Test
    public void testUpdateName() {
        Task task = new Task("123", "Homework", "Finish Java project");
        task.setName("Math Homework");
        assertEquals("Math Homework", task.getName());
    }

    @Test
    public void testUpdateDescription() {
        Task task = new Task("123", "Homework", "Finish Java project");
        task.setDescription("Finish Java milestone assignment");
        assertEquals("Finish Java milestone assignment", task.getDescription());
    }

    @Test
    public void testUpdatedNameCannotBeNull() {
        Task task = new Task("123", "Homework", "Finish Java project");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setName(null);
        });
    }

    @Test
    public void testUpdatedDescriptionCannotBeNull() {
        Task task = new Task("123", "Homework", "Finish Java project");

        assertThrows(IllegalArgumentException.class, () -> {
            task.setDescription(null);
        });
    }
}