package com.mycompany.app.task.controller;

import java.util.List;

import com.mycompany.app.exceptions.TaskException;
import com.mycompany.app.exceptions.TaskValidationException;
import com.mycompany.app.task.model.Task;
import com.mycompany.app.task.model.TaskRepository;

public class TaskController {
    //* Queremos que sea inmutable, no queremos que la referencia cambie
    //* durante la vida del controlador
    //* Queremos que sea seguro, que no podamos cambiar accidentalmente su contenido
    //* Y queremos que sea claro, ya que indicamos que este repositorio es una dependencia
    //* esencial y constante para el controlador
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //! Lanzamos los errores para manejarlos en la vista
    public void addTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        this.taskRepository.save(new Task(id, title, description, completed));
        System.out.println("La tarea fue agregada correctamente");
    }

    public void removeTask(String id) throws TaskValidationException, TaskException {
        if(id==null || id.trim().isEmpty()) throw new TaskValidationException("El id no puede estar vacio");
        this.taskRepository.remove(id);
    }

    public void showTasks() throws TaskValidationException, TaskException {
        List<Task> tasks = this.taskRepository.findAll();
        if (tasks.isEmpty()) throw new TaskValidationException("La lista no puede estar vacia");

        for (Task task: tasks) {
            System.out.println(task);
        }
    }

    public void showCompletedTasks() throws TaskValidationException, TaskException {
        List<Task> completedTasks = this.taskRepository.findCompletedTasks();

        for (Task task: completedTasks) {
            System.out.println(task);
        }
    }
    public void showPendingTasks() throws TaskValidationException, TaskException {
        List<Task> pendingTasks = this.taskRepository.findPendingTasks();

        for (Task task: pendingTasks) {
            System.out.println(task);
        }
    }

    public void updateTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        this.taskRepository.updateTask(new Task(id, title, description, completed));
        System.out.println("La tarea fue agregada correctamente");
    }

    public void updateCompletedTask(String id, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, completed);
        this.taskRepository.updateTaskCompleted(id, completed);
    }

    private void validateTaskData(String id, String title, String description, Boolean completed) throws TaskValidationException {
        if(id==null || id.trim().isEmpty()) throw new TaskValidationException("El id no puede estar vacio");
        if(title==null || id.trim().isEmpty()) throw new TaskValidationException("El titulo no puede estar vacio");
        if(description==null || id.trim().isEmpty()) throw new TaskValidationException("La descripcion no puede estar vacia");
        if(completed==null) throw new TaskValidationException("El estado no puede ser nulo");
    }

    private void validateTaskData(String id, Boolean completed) throws TaskValidationException {
        if(id==null || id.trim().isEmpty()) throw new TaskValidationException("El id no puede estar vacio");
        if(completed==null) throw new TaskValidationException("El estado no puede ser nulo");
    }
}
