package com.mycompany.app;

import com.mycompany.app.task.controller.TaskController;
import com.mycompany.app.task.model.TaskRepository;
import com.mycompany.app.task.view.TaskView;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        TaskRepository repository = new TaskRepository();
        TaskController controller = new TaskController(repository);
        TaskView view = new TaskView(controller, null);

        view.showMenu();
    }
}
