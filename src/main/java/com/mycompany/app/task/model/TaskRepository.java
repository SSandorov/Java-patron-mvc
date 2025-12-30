package com.mycompany.app.task.model;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.app.exceptions.TaskException;
import com.mycompany.app.persistence.TaskPersistence;

public class TaskRepository {
    List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        this.tasks = TaskPersistence.loadTasks();
    }

    //! Lanzamos los errores para manejarlos en la vista
    public void save(Task task) throws TaskException {
        if (this.tasks.contains(task)) {
            throw new TaskException("La tarea ya existe en nuestra db");
        }
        this.tasks.add(task);
        TaskPersistence.saveTasks(this.tasks);
    }

    public Task findById(String id) {
        for (Task task: this.tasks) {
            if (task.getId().equals(id)) return task;
        }

        return null;
    }

    public List<Task> findCompletedTasks() throws TaskException {
        List<Task> completedTasks = new ArrayList<>();
        for (Task task: this.tasks) {
            if (task.getCompleted()) completedTasks.add(task);
        }

        if (completedTasks.isEmpty()) throw new TaskException("No hay tareas completadas");

        return completedTasks;
    }

    public List<Task> findPendingTasks() throws TaskException {
        List<Task> pendingTasks = new ArrayList<>();
        for (Task task: this.tasks) {
            if (!task.getCompleted()) pendingTasks.add(task);
        }

        if (pendingTasks.isEmpty()) throw new TaskException("No hay tareas pendientes");

        return pendingTasks;
    }

    public void remove(String id) throws TaskException {
        Task task = findById(id);
        if (task == null) {
            throw new TaskException("La tarea no puede ser nula");
        }
        //* We use the equals and hasCode methods in the Task class to use the contains method correctly
        if(!this.tasks.contains(task)) {
            throw new TaskException("La tarea no existe ne la lista");
        }
        this.tasks.remove(task);
        TaskPersistence.saveTasks(this.tasks);
    }

    public void remove(Task task) throws TaskException {
        if (task == null) {
            throw new TaskException("La tarea no puede ser nula");
        }
        this.tasks.remove(task);
        TaskPersistence.saveTasks(this.tasks);
    }

    public List<Task> findAll() throws TaskException {
        if (this.tasks.isEmpty()) {
            throw new TaskException("La lista esta vacia");
        }
        return this.tasks;
    }

    public Integer findIndexById(String id) {
        for (int i = 0; i<= tasks.size(); i++) {
            if (this.tasks.get(i).getId().equals(id)) return i;
        }

        return -1;
    }

    public void updateTask(Task updateTask) throws TaskException {
        if (updateTask == null) {
            throw new TaskException("La tarea no puede ser nula");
        }
        int index = findIndexById(updateTask.getId());
        if (index == -1) {
            throw new TaskException("El indice no es valido");
        }
        tasks.set(index, updateTask);
        TaskPersistence.saveTasks(this.tasks);
    }

    public void updateTaskCompleted(String id, Boolean completed) throws TaskException {
        int index = findIndexById(id);
        if (index == -1) {
            throw new TaskException("El indice no es valido");
        }
        this.tasks.get(index).setCompleted(completed);
        TaskPersistence.saveTasks(this.tasks);
    }
}
