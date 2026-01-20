package Main;

import controller.TaskManager;
import ui.TaskViewer;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        new TaskViewer(manager).setVisible(true);
    }
}
