package org.example;

import lombok.Getter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ToDo {
    @Getter
    private static final ArrayList<Task> tasks = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "tasks.txt";

    public int getTaskCount() {
        return tasks.size();
    }

    public void main(String[] args) {
        loadTask();
        while (true) {
            showMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        addTask();
                        saveTask();
                        break;
                    case 2:
                        showTask();
                        break;
                    case 3:
                        deleteTask();
                        break;
                    case 4:
                        editTask();
                        break;
                    case 5:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice! Please select a number from 1 to 5.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                if (scanner.hasNextLine()) {
                    scanner.nextLine();
                }
            }
        }
    }

    public void showMenu() {
        System.out.println("Choose action:");
        System.out.println("1. Add task");
        System.out.println("2. Show tasks");
        System.out.println("3. Delete task");
        System.out.println("4. Edit task");
        System.out.println("5. Exit");
    }

    public void showTask() {
        if (tasks.isEmpty()) {
            System.out.println("List of tasks is empty");
            return;
        }

        System.out.println("========= List of tasks =========");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void addTask() {
        System.out.println("Enter task name:");
        String taskName = scanner.nextLine();
        if (taskName.isEmpty()) {
            System.out.println("Task name can't be empty.");
            return;
        }

        System.out.println("Enter task description:");
        String taskDescription = scanner.nextLine();
        if (taskDescription.isEmpty()) {
            System.out.println("Task description can't be empty.");
            return;
        }

        tasks.add(new Task(taskName, taskDescription));
    }

    public void saveTask() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.write(task.toString());
                writer.newLine();
            }
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteTask() {
        if (tasks.isEmpty()) {
            System.out.println("List of tasks is empty");
            return;
        }

        showTask();
        System.out.println("Enter task id to delete:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Task taskToDelete = null;
        for (Task task : tasks) {
            if (task.getId() == id) {
                taskToDelete = task;
                break;
            }
        }

        if (taskToDelete != null) {
            tasks.remove(taskToDelete);
            saveTask();
            System.out.println("Task deleted successfully");
        } else {
            System.out.println("Invalid task id");
        }
    }

    public void editTask() {
        if (tasks.isEmpty()) {
            System.out.println("List of tasks is empty");
            return;
        }

        showTask();
        System.out.println("Enter task id to edit:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Task taskToEdit = null;
        for (Task task : tasks) {
            if (task.getId() == id) {
                taskToEdit = task;
                break;
            }
        }

        if (taskToEdit != null) {
            System.out.println("Enter new task name (current: " + taskToEdit.getTaskName() + "):");
            String taskName = scanner.nextLine();
            if (!taskName.isEmpty()) {
                taskToEdit.setTaskName(taskName);
            }

            System.out.println("Enter new task description (current: " + taskToEdit.getTaskDescription() + "):");
            String taskDescription = scanner.nextLine();
            if (!taskDescription.isEmpty()) {
                taskToEdit.setTaskDescription(taskDescription);
            }

            saveTask();
            System.out.println("Task edited successfully");
        } else {
            System.out.println("Invalid task id");
        }
    }

    public void loadTask() {
        tasks.clear();
        Task.setCount(0);

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        int maxId = -1;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.startsWith("id=")) {
                    continue;
                }

                try {
                    int idStart = line.indexOf("id=") + 3;
                    int idEnd = line.indexOf(",", idStart);
                    int id = Integer.parseInt(line.substring(idStart, idEnd).trim());

                    int nameStart = line.indexOf("taskName='") + 10;
                    int nameEnd = line.indexOf("'", nameStart);
                    String taskName = line.substring(nameStart, nameEnd);

                    int descStart = line.indexOf("taskDescription='") + 17;
                    int descEnd = line.indexOf("'", descStart);
                    String taskDescription = line.substring(descStart, descEnd);

                    Task task = new Task(taskName, taskDescription);
                    task.setId(id);
                    tasks.add(task);

                    if (id > maxId) {
                        maxId = id;
                    }
                } catch (Exception e) {
                    System.out.println("Error parsing line: " + line);
                    System.out.println("Error: " + e.getMessage());
                }
            }

            Task.setCount(maxId + 1);
            if (!tasks.isEmpty()) {
                System.out.println("Tasks loaded successfully. Total: " + tasks.size());
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
