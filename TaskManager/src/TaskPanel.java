import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;


public class TaskPanel extends JPanel {
    private final TaskManager taskManager;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JSpinner prioritySpinner;
    private JSpinner dateSpinner;

    public TaskPanel(TaskManager taskManager) {
        this.taskManager = taskManager;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = createInputPanel();
        add(inputPanel, BorderLayout.NORTH);

        String[] columns = {"Title", "Description", "Priority", "Due Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        taskTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(taskTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTaskList();
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

        panel.add(new JLabel("Title:"));
        titleField = new JTextField();
        panel.add(titleField);

        panel.add(new JLabel("Description:"));
        descriptionArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(descriptionArea));

        panel.add(new JLabel("Priority (1-3):"));
        prioritySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 3, 1));
        panel.add(prioritySpinner);

        panel.add(new JLabel("Due Date:"));
        dateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        panel.add(dateSpinner);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(e -> addTask());

        JButton removeButton = new JButton("Remove Selected");
        removeButton.addActionListener(e -> removeSelectedTask());

        JButton sortButton = new JButton("Sort Tasks");
        sortButton.addActionListener(e -> sortTasks());

        panel.add(addButton);
        panel.add(removeButton);
        panel.add(sortButton);

        return panel;
    }

    private void addTask() {
        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();
        int priority = (int) prioritySpinner.getValue();
        LocalDate dueDate = ((java.util.Date) dateSpinner.getValue()).toInstant()
                .atZone(java.time.ZoneId.systemDefault())
                .toLocalDate();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Task task = new Task(title, description, priority, dueDate);
        taskManager.addTask(task);
        refreshTaskList();
        clearInputFields();
    }

    private void removeSelectedTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow >= 0) {
            Task task = taskManager.getAllTasks().get(selectedRow);
            taskManager.removeTask(task);
            refreshTaskList();
        } else {
            JOptionPane.showMessageDialog(this, "Please select a task to remove",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void sortTasks() {
        taskManager.sortTasks();
        refreshTaskList();
    }

    private void refreshTaskList() {
        tableModel.setRowCount(0);

        for (Task task : taskManager.getAllTasks()) {
            Object[] row = {
                    task.getTitle(),
                    task.getDescription(),
                    task.getPriority(),
                    task.getDueDate(),
                    task.isCompleted() ? "Completed" : "Pending"
            };
            tableModel.addRow(row);
        }
    }

    private void clearInputFields() {
        titleField.setText("");
        descriptionArea.setText("");
        prioritySpinner.setValue(1);
        dateSpinner.setValue(java.util.Calendar.getInstance().getTime());
    }
}
