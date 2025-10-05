import java.time.LocalDate;


public class Task implements Comparable<Task> {
    private String title;
    private String description;
    private int priority;  // 1 = High, 2 = Medium, 3 = Low
    private LocalDate dueDate;
    private boolean isCompleted;

    public Task(String title, String description, int priority, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.isCompleted = false;
    }

    public String getTitle() {

        return title;
    }
    public String getDescription() {

        return description;
    }
    public int getPriority() {

        return priority;
    }
    public LocalDate getDueDate() {

        return dueDate;
    }
    public boolean isCompleted() {

        return isCompleted;
    }
    public void setCompleted(boolean completed) {

        isCompleted = completed;
    }

    @Override
    public String toString() {
        return String.format("%s (Priority: %d, Due: %s, %s)",
                title,
                priority,
                dueDate,
                isCompleted ? "Completed" : "Pending");
    }

    @Override
    public int compareTo(Task other) {
        int priorityCompare = Integer.compare(this.priority, other.priority);
        if (priorityCompare != 0) {
            return priorityCompare;
        }
        return this.dueDate.compareTo(other.dueDate);
    }
}
