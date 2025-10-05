import java.io.*;
import java.time.LocalDate;
import java.util.*;


public class TaskManager {
    private List<Task> tasks;
    private static final String FILE_NAME = "tasks.csv";

    public TaskManager() {
        tasks = new ArrayList<>();
        loadTasks();
    }

    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    public void removeTask(Task task) {
        tasks.remove(task);
        saveTasks();
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }


    public void sortTasks() {
        int n = tasks.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (tasks.get(j).compareTo(tasks.get(j + 1)) > 0) {
                    Task temp = tasks.get(j);
                    tasks.set(j, tasks.get(j + 1));
                    tasks.set(j + 1, temp);
                }
            }
        }
        saveTasks();
    }

    private void saveTasks() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.println(String.format("%s|%s|%d|%s|%b",
                        task.getTitle(),
                        task.getDescription(),
                        task.getPriority(),
                        task.getDueDate(),
                        task.isCompleted()));
            }
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }

    private void loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split("\\|");
                if (parts.length == 5) {
                    Task task = new Task(
                            parts[0],
                            parts[1],
                            Integer.parseInt(parts[2]),
                            LocalDate.parse(parts[3])
                    );
                    task.setCompleted(Boolean.parseBoolean(parts[4]));
                    tasks.add(task);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
        }
    }
}
