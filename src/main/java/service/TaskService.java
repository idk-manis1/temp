package service;

import model.Task;
import repository.TaskRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class TaskService {

    private static final List<String> VALID_STATUSES   = Arrays.asList("Pending", "Completed");
    private static final List<String> VALID_PRIORITIES = Arrays.asList("Low", "Medium", "High");

    private final TaskRepository repository;

    public TaskService() {
        this.repository = new TaskRepository();
    }

    public String addTask(String title, String description, String status,
                          String priority, String dueDateStr) {
        if (title == null || title.trim().isEmpty()) {
            return "Title cannot be empty.";
        }
        if (!VALID_STATUSES.contains(status)) {
            return "Status must be 'Pending' or 'Completed'.";
        }
        if (!VALID_PRIORITIES.contains(priority)) {
            return "Priority must be 'Low', 'Medium', or 'High'.";
        }

        LocalDate dueDate = null;
        if (dueDateStr != null && !dueDateStr.trim().isEmpty()) {
            try {
                dueDate = LocalDate.parse(dueDateStr.trim());
            } catch (DateTimeParseException e) {
                return "Due date must be in YYYY-MM-DD format.";
            }
        }

        Task task = new Task(
            title.trim(),
            description == null ? "" : description.trim(),
            status,
            priority,
            dueDate
        );

        boolean success = repository.addTask(task);
        return success ? "Task added successfully." : "Failed to add task.";
    }

    public List<Task> getAllTasks() {
        return repository.getAllTasks();
    }

    public Task getTaskById(int id) {
        if (id <= 0) return null;
        return repository.getTaskById(id);
    }

    public String updateTask(int id, String newTitle, String newDescription,
                             String newStatus, String newPriority, String newDueDateStr) {
        Task existing = repository.getTaskById(id);
        if (existing == null) {
            return "Task with ID " + id + " not found.";
        }

        if (newTitle != null && !newTitle.trim().isEmpty()) {
            existing.setTitle(newTitle.trim());
        }
        if (newDescription != null && !newDescription.trim().isEmpty()) {
            existing.setDescription(newDescription.trim());
        }
        if (newStatus != null && !newStatus.trim().isEmpty()) {
            if (!VALID_STATUSES.contains(newStatus)) {
                return "Status must be 'Pending' or 'Completed'.";
            }
            existing.setStatus(newStatus);
        }
        if (newPriority != null && !newPriority.trim().isEmpty()) {
            if (!VALID_PRIORITIES.contains(newPriority)) {
                return "Priority must be 'Low', 'Medium', or 'High'.";
            }
            existing.setPriority(newPriority);
        }
        if (newDueDateStr != null && !newDueDateStr.trim().isEmpty()) {
            try {
                existing.setDueDate(LocalDate.parse(newDueDateStr.trim()));
            } catch (DateTimeParseException e) {
                return "Due date must be in YYYY-MM-DD format.";
            }
        }

        boolean success = repository.updateTask(existing);
        return success ? "Task updated successfully." : "Failed to update task.";
    }

    public String deleteTask(int id) {
        Task existing = repository.getTaskById(id);
        if (existing == null) {
            return "Task with ID " + id + " not found.";
        }
        boolean success = repository.deleteTask(id);
        return success ? "Task deleted successfully." : "Failed to delete task.";
    }

    public List<Task> searchTasks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllTasks();
        }
        return repository.searchTasks(keyword.trim());
    }

    public List<Task> filterByStatus(String status) {
        if (!VALID_STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
        return repository.getTasksByStatus(status);
    }
}
