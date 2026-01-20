package ui;

import controller.TaskManager;
import model.Task;

import javax.swing.*;
import java.awt.*;

public class TaskForm extends JDialog {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TaskManager taskManager;
    private TaskViewer viewer;

    private JTextField txtId, txtName;
    private JTextArea txtDesc;
    private JComboBox<String> statusBox;

    public TaskForm(TaskViewer viewer, TaskManager manager) {
        this.viewer = viewer;
        this.taskManager = manager;

        setTitle("Add Task");
        setSize(400, 300);
        setLayout(new BorderLayout());
        setModal(false);

        JPanel form = new JPanel(new GridLayout(4, 2));

        txtId = new JTextField(String.valueOf(manager.generateTaskId()));
        txtId.setEditable(false);

        txtName = new JTextField();
        txtDesc = new JTextArea();
        statusBox = new JComboBox<>(
                new String[]{"Not Started", "Ongoing", "Completed"}
        );

        form.add(new JLabel("Task ID:"));
        form.add(txtId);
        form.add(new JLabel("Task Name:"));
        form.add(txtName);
        form.add(new JLabel("Description:"));
        form.add(new JScrollPane(txtDesc));
        form.add(new JLabel("Status:"));
        form.add(statusBox);

        JButton save = new JButton("Save Task");
        save.addActionListener(e -> saveTask());

        add(form, BorderLayout.CENTER);
        add(save, BorderLayout.SOUTH);
    }

    private void saveTask() {
        if (txtName.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Task Name is required.");
            return;
        }

        Task task = new Task(
                Integer.parseInt(txtId.getText()),
                txtName.getText(),
                txtDesc.getText(),
                statusBox.getSelectedItem().toString()
        );

        taskManager.addTask(task);
        viewer.refreshTable();
        dispose();
    }
}

