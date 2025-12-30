package com.mycompany.app.task.view;

import java.util.Scanner;

import com.mycompany.app.exceptions.TaskException;
import com.mycompany.app.exceptions.TaskValidationException;
import com.mycompany.app.task.controller.TaskController;
import com.mycompany.app.task.model.Task;

public class TaskView {
    //* Igual que en el controlador con la referencia al modelo, en la
    //* vista queremos una referencia al controlador que sea inmutable, segura y clara
    private final TaskController taskController;
    private final Scanner scanner;

    public TaskView(TaskController taskController, Scanner scanner) {
        this.taskController = taskController;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        while (true) { 
            System.out.println("\n Gestion de Tareas");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Eliminar Tarea");
            System.out.println("3. Actualizar Tarea");
            System.out.println("4. Actualizar estado de la tarea");
            System.out.println("5. Mostrar Tareas");
            System.out.println("6. Mostrar Tareas Completadas");
            System.out.println("7. Mostrar Tareas Pendientes");
            System.out.println("8. Salir");
            System.out.println("Selecciona una opcion");

            String option = this.scanner.nextLine();
            switch (option) {
                case "1":
                    this.addTaskView();
                    break;
                case "2":
                    this.removeTaskView();
                    break;
                case "3":
                    this.updateTaskView();
                    break;
                case "4":
                    this.updateCompletedTaskView();
                    break;
                case "5":
                    this.showTasksView();
                    break;
                case "6":
                    this.showCompletedTasksView();
                    break;
                case "7":
                    this.showPendingTasksView();
                    break;
                case "8":
                    System.out.println("Saliendo del sistema");
                    return;
                default:
                    System.out.println("Opcion invalidad, intente nuevamente");
            }

        }
    }

    public void addTaskView() {

        try {
            Task task = this.getTaskInput();
            System.out.println("Tarea agregada correctamente");
            this.taskController.addTask(task.getId(), task.getTitle(), task.getDescription(), task.getCompleted());
        //! En la vista manejamos las excepciones
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.printStackTrace();
        }

    }

    public void removeTaskView() {
        
        try {
            System.out.println("Ingrese el Id a eliminar");
            String id = this.scanner.nextLine();

            System.out.println("Tarea eliminada correctamente");
            this.taskController.removeTask(id);
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showTasksView() {
        try {
            this.taskController.showTasks();
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void updateTaskView() {

        try {
            
            Task task = this.getTaskInput();
            System.out.println("Tarea actualizada correctamente");
            this.taskController.updateTask(task.getId(), task.getTitle(), task.getDescription(), task.getCompleted());
        //! En la vista manejamos las excepciones
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.printStackTrace();
        }

    }

    public void updateCompletedTaskView() {

        try {
            System.out.println("Ingrese el ID de la tarea");
            String id = scanner.nextLine();
            Boolean completed = null;
            while(completed == null) {
                System.out.println("Esta completada la tarea? true/false");
                String input = this.scanner.nextLine().trim().toLowerCase();
                if(input.equals("true")) {
                    completed = true;
                } else if (input.equals("false")) {
                    completed = false;
                } else {
                    System.out.println("El valor ingresado no es correcto, ingreso 'true' or 'false'");
                }
            }
            this.taskController.updateCompletedTask(id, completed);
            System.out.println("Estado de la tarea actualizada correctamente");
        //! En la vista manejamos las excepciones
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.printStackTrace();
        }

    }

    public void showCompletedTasksView() {
        try {
            System.out.println("Tareas completadas");
            this.taskController.showCompletedTasks();
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showPendingTasksView() {
        try {
            System.out.println("Tareas pendientes");
            this.taskController.showPendingTasks();
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private Task getTaskInput() {
        String id;
        String title;
        String description;
        Boolean completed = null;
        do { 
            System.out.println("Ingresar ID");
            id = this.scanner.nextLine();
            if(id.isEmpty()) {
                System.out.println("El id no puede estar vacio");
            }
        } while (id.isEmpty());
        
        do { 
            System.out.println("Ingresar titulo");
            title = this.scanner.nextLine();
            if(title.isEmpty()) {
                System.out.println("El titulo no puede estar vacio");
            }
        } while (title.isEmpty());
        
        do { 
            System.out.println("Ingresar descripcion");
            description = this.scanner.nextLine();
            if(description.isEmpty()) {
                System.out.println("La descripcion no puede estar vacia");
            }
        } while (description.isEmpty());

        while(completed == null) {
            System.out.println("Esta completada la tarea? true/false");
            String input = this.scanner.nextLine().trim().toLowerCase();
            if(input.equals("true")) {
                completed = true;
            } else if (input.equals("false")) {
                completed = false;
            } else {
                System.out.println("El valor ingresado no es correcto, ingreso 'true' or 'false'");
            }
        }

        return new Task(id, title, description, completed);
    }
}
