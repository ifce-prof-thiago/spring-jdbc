package br.edu.ifce.mn.ads.tasks;

import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("tasks")
public class TaskController {
    @Autowired
    JdbcTemplate jdbc;

    @PostMapping
    void createTask(@RequestBody CreateTask task) {
        IO.println("Task created: " + task);
        String sql = "INSERT INTO tasks(name, is_completed) VALUES (?, ?)";
        jdbc.update(
                sql,
                task.name,
                task.isCompleted
        );
    }

    record CreateTask(String name, Boolean isCompleted) {
    }

    @PutMapping("{task_id}")
    void updateTask(@PathVariable("task_id") Long taskId, @RequestBody UpdateTask task) {
        String sql = "UPDATE tasks SET name=?, is_completed=? WHERE id=?";
        jdbc.update(
                sql,
                task.name,
                task.isCompleted,
                taskId
        );
    }

    record UpdateTask(String name, Boolean isCompleted) {
    }

    @DeleteMapping("{task_id}")
    void deleteTask(@PathVariable("task_id") Long taskId) {
        String sql = "DELETE FROM tasks WHERE id=?";
        jdbc.update(sql, taskId);
    }

    @GetMapping
    List<FilterTask> filterTasks() {
        String sql = "SELECT * FROM tasks";
        return jdbc.query(sql, (rs, rowNumber) -> new FilterTask(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getBoolean("is_completed"),
                rs.getTimestamp("created_at").toLocalDateTime()
        ));
    }

    record FilterTask(Long id, String name, Boolean isCompleted, LocalDateTime createdAt) {
    }
}


