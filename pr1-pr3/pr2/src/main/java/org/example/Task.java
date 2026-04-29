package org.example;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Task {
    private int id;
    @Getter
    private static int count = 0;
    private String taskName;
    private String taskDescription;

    public Task(String taskName, String taskDescription) {
        this.id = count++;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
    }

    public static void setCount(int count) {
        Task.count = count;
    }

    @Override
    public String toString() {
        return
                "id=" + id +
                        ", taskName='" + taskName + '\'' +
                        ", taskDescription='" + taskDescription + '\'' ;
    }
}
