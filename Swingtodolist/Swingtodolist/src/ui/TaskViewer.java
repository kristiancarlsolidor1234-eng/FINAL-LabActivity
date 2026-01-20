package ui;

import controller.TaskManager;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TaskViewer extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TaskManager taskManager;
    private JTable table;
    private DefaultTableModel tableModel;
    private TaskForm taskForm;

    public TaskViewer(TaskManager taskManager) {
        this.taskManager = taskManager;

        setTitle("Task Manager");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton addButton = new JButton("Add Task");
        add(addButton, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new Object[]{"Task ID", "Task Name", "Task Description", "Status"}, 0
        );
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            if (taskForm == null || !taskForm.isDisplayable()) {
                taskForm = new TaskForm(this, taskManager);
                taskForm.setVisible(true);
            }
        });
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Task t : taskManager.getTasks()) {
            tableModel.addRow(new Object[]{
                    t.getTaskId(),
                    t.getTaskName(),
                    t.getTaskDescription(),
                    t.getStatus()
            });
        }
    }
}
