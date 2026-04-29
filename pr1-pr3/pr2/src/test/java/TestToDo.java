import org.example.Task;
import org.example.ToDo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class TestToDo {
    private ToDo todo;
    private ByteArrayInputStream testIn;
    private ByteArrayOutputStream testOut;
    private PrintStream originalOut;
    private InputStream originalIn;
    private static final String TEST_FILE = "tasks.txt";

    public void simleInput(String input) {
        testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);
        todo = new ToDo();
    }

    @BeforeEach
    void setUp() throws IOException {
        originalOut = System.out;
        originalIn = System.in;
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
        ToDo.getTasks().clear();
        Task.setCount(0);
        todo = new ToDo();
        Files.deleteIfExists(Path.of(TEST_FILE));
    }

    @AfterEach
    void ternDown() throws IOException {
        System.setOut(originalOut);
        System.setIn(originalIn);
        Files.deleteIfExists(Path.of(TEST_FILE));
    }

    @Test
    void showTest() {
        todo.showMenu();
        String output = testOut.toString();
        Assertions.assertTrue(output.contains("Choose action:"));
        Assertions.assertTrue(output.contains("1. Add task"));
        Assertions.assertTrue(output.contains("5. Exit"));
    }

    @Test
    void taskFullTest() {
        ArrayList<Task> tasks = todo.getTasks();
        tasks.add(new Task("name", "description"));
        todo.showTask();
        Assertions.assertTrue(testOut.toString().contains("List of tasks"));
        Assertions.assertTrue(testOut.toString().contains("name"));
    }

    @Test
    void addTaskTest() {
        simleInput("Task1\nDescription\n");
        todo.addTask();
        Assertions.assertEquals(1, todo.getTaskCount());
    }

    @Test
    void saveTaskTest() {
        todo.getTasks().add(new Task("name", "description"));
        todo.saveTask();
        Assertions.assertTrue(Files.exists(Path.of(TEST_FILE)));
    }

    @Test
    void deleteTaskTest() {
        Task task = new Task("name", "description");
        todo.getTasks().add(task);
        simleInput(task.getId() + "\n");
        todo.deleteTask();
        Assertions.assertEquals(0, todo.getTaskCount());
    }

    @Test
    void editTaskTest() {
        Task task = new Task("old", "Oldde");
        ToDo.getTasks().add(task);
        int id = task.getId();
        simleInput(id + "\nNewName\nNewDesc\n");
        todo.editTask();
        Assertions.assertEquals("NewName", ToDo.getTasks().getLast().getTaskName());
        Assertions.assertEquals("NewDesc", ToDo.getTasks().getLast().getTaskDescription());
    }

    @Test
    void loadTaskTest() throws IOException {
        String taskLine = "id=1, taskName='name', taskDescription='description'\n";
        Files.writeString(Path.of(TEST_FILE), taskLine);
        todo.loadTask();
        Assertions.assertEquals(1, todo.getTaskCount());
    }
}
