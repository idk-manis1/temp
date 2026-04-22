package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task {

    private int id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private LocalDateTime createdAt;
    private LocalDate dueDate;

    public Task() {}

    public Task(String title, String description, String status, String priority, LocalDate dueDate) {
        this.title       = title;
        this.description = description;
        this.status      = status;
        this.priority    = priority;
        this.dueDate     = dueDate;
    }

    public Task(int id, String title, String description, String status,
                String priority, LocalDateTime createdAt, LocalDate dueDate) {
        this.id          = id;
        this.title       = title;
        this.description = description;
        this.status      = status;
        this.priority    = priority;
        this.createdAt   = createdAt;
        this.dueDate     = dueDate;
    }

    public int getId()                      { return id; }
    public void setId(int id)               { this.id = id; }

    public String getTitle()                { return title; }
    public void setTitle(String title)      { this.title = title; }

    public String getDescription()                  { return description; }
    public void setDescription(String description)  { this.description = description; }

    public String getStatus()               { return status; }
    public void setStatus(String status)    { this.status = status; }

    public String getPriority()                 { return priority; }
    public void setPriority(String priority)    { this.priority = priority; }

    public LocalDateTime getCreatedAt()                 { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt)   { this.createdAt = createdAt; }

    public LocalDate getDueDate()               { return dueDate; }
    public void setDueDate(LocalDate dueDate)   { this.dueDate = dueDate; }

    @Override
    public String toString() {
        String due     = (dueDate != null) ? dueDate.toString() : "N/A";
        String created = (createdAt != null) ? createdAt.toString().replace("T", " ").substring(0, 19) : "N/A";
        return String.format(
            "+-- ID: %-4d -----------------------------------------------+%n" +
            "|  Title      : %-40s|%n" +
            "|  Description: %-40s|%n" +
            "|  Status     : %-15s Priority : %-10s|%n" +
            "|  Created At : %-22s Due Date: %-6s|%n" +
            "+-----------------------------------------------------------+",
            id,
            truncate(title, 40),
            truncate(description, 40),
            status, priority,
            created, due
        );
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max - 3) + "..." : s;
    }
}
