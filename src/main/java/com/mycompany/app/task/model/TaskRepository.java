package com.mycompany.app.task.model;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {
    List<Task> tasks = new ArrayList<>();

    public void save(Task task) {
        this.tasks.add(task);
    }

    public Task findById(String id) {
        for (Task task: this.tasks) {
            if (task.getId().equals(id)) return task;
        }

        return null;
    }

    public void remove(String id) {
        Task task = findById(id);
        this.tasks.remove(task);
    }

    public List<Task> findAll() {
        return this.tasks;
    }

    public Integer findIndexById(String id) {
        for (int i = 0; i<= tasks.size(); i++) {
            if (this.tasks.get(i).getId().equals(id)) return i;
        }

        return -1;
    }
}
