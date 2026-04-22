package main;

import model.Task;
import service.TaskService;
import util.DBConnection;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final TaskService service = new TaskService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1  -> addTaskFlow();
                case 2  -> viewAllTasksFlow();
                case 3  -> updateTaskFlow();
                case 4  -> deleteTaskFlow();
                case 5  -> searchTasksFlow();
                case 6  -> filterTasksFlow();
                case 0  -> running = false;
                default -> print("Invalid choice. Please try again.");
            }
        }

        print("\nGoodbye!\n");
        DBConnection.closeConnection();
        scanner.close();
    }

    private static void printBanner() {
        System.out.println("\n+------------------------------------------+");
        System.out.println("|          CLI TASK MANAGER                |");
        System.out.println("|    Java + MySQL + Docker Edition         |");
        System.out.println("+------------------------------------------+");
    }

    private static void printMainMenu() {
        System.out.println("\n+----------------- MAIN MENU ----------------+");
        System.out.println("|  1. Add Task                               |");
        System.out.println("|  2. View All Tasks                         |");
        System.out.println("|  3. Update Task                            |");
        System.out.println("|  4. Delete Task                            |");
        System.out.println("|  5. Search Tasks                           |");
        System.out.println("|  6. Filter by Status                       |");
        System.out.println("|  0. Exit                                   |");
        System.out.println("+--------------------------------------------+");
    }

    private static void addTaskFlow() {
        printSectionHeader("ADD NEW TASK");

        String title = readString("  Title (required): ");
        if (title.isEmpty()) {
            print("Title is required. Returning to menu.");
            return;
        }
        String description = readString("  Description      : ");
        String status    = readEnum("  Status [Pending/Completed] (default Pending): ", new String[]{"Pending", "Completed"}, "Pending");
        String priority  = readEnum("  Priority [Low/Medium/High] (default Medium): ", new String[]{"Low", "Medium", "High"}, "Medium");
        String dueDate   = readString("  Due Date (YYYY-MM-DD, leave blank to skip): ");

        print(service.addTask(title, description, status, priority, dueDate));
    }

    private static void viewAllTasksFlow() {
        printSectionHeader("ALL TASKS");
        printTaskList(service.getAllTasks());
    }

    private static void updateTaskFlow() {
        printSectionHeader("UPDATE TASK");

        int id = readInt("  Enter Task ID to update: ");
        Task task = service.getTaskById(id);
        if (task == null) {
            print("Task with ID " + id + " not found.");
            return;
        }

        print("\n  Current task details:");
        print(task.toString());
        print("\n  Press ENTER to keep current value.\n");

        String newTitle       = readString("  New Title [" + task.getTitle() + "]: ");
        String newDescription = readString("  New Description [" + task.getDescription() + "]: ");
        String newStatus      = readEnum(
            "  New Status [Pending/Completed] current=" + task.getStatus() + ": ",
            new String[]{"Pending", "Completed"}, ""
        );
        String newPriority    = readEnum(
            "  New Priority [Low/Medium/High] current=" + task.getPriority() + ": ",
            new String[]{"Low", "Medium", "High"}, ""
        );
        String newDueDate = readString("  New Due Date (YYYY-MM-DD) [" +
            (task.getDueDate() != null ? task.getDueDate() : "N/A") + "]: ");

        print(service.updateTask(id, newTitle, newDescription, newStatus, newPriority, newDueDate));
    }

    private static void deleteTaskFlow() {
        printSectionHeader("DELETE TASK");

        int id = readInt("  Enter Task ID to delete: ");
        Task task = service.getTaskById(id);
        if (task == null) {
            print("Task with ID " + id + " not found.");
            return;
        }

        print("\n  Task to be deleted:");
        print(task.toString());
        String confirm = readString("\n  Are you sure? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            print(service.deleteTask(id));
        } else {
            print("Deletion cancelled.");
        }
    }

    private static void searchTasksFlow() {
        printSectionHeader("SEARCH TASKS");
        String keyword = readString("  Enter keyword to search: ");
        List<Task> results = service.searchTasks(keyword);
        print("  Found " + results.size() + " result(s):");
        printTaskList(results);
    }

    private static void filterTasksFlow() {
        printSectionHeader("FILTER BY STATUS");
        System.out.println("  1. Pending");
        System.out.println("  2. Completed");
        int choice = readInt("  Choose filter: ");

        String status;
        if      (choice == 1) status = "Pending";
        else if (choice == 2) status = "Completed";
        else { print("Invalid choice."); return; }

        List<Task> tasks = service.filterByStatus(status);
        print("  " + status + " tasks (" + tasks.size() + "):");
        printTaskList(tasks);
    }

    private static void printSectionHeader(String title) {
        System.out.println("\n==========================================");
        System.out.println("  " + title);
        System.out.println("==========================================");
    }

    private static void printTaskList(List<Task> tasks) {
        if (tasks.isEmpty()) {
            print("  No tasks found.");
        } else {
            tasks.forEach(t -> System.out.println(t));
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                print("  Please enter a valid number.");
            }
        }
    }

    private static String readEnum(String prompt, String[] validValues, String defaultValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) return defaultValue;
            for (String v : validValues) {
                if (v.equalsIgnoreCase(input)) return v;
            }
            System.out.println("  Invalid value. Choose from: " + String.join(", ", validValues));
        }
    }

    private static void print(String msg) {
        System.out.println(msg);
    }
}
