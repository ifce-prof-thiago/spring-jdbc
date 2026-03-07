package br.edu.ifce.mn.ads.tasks.controller;

import br.edu.ifce.mn.ads.tasks.application.create.CreateTask;
import br.edu.ifce.mn.ads.tasks.application.create.CreateTaskInput;
import br.edu.ifce.mn.ads.tasks.application.delete.DeleteTask;
import br.edu.ifce.mn.ads.tasks.application.filter.FilterTask;
import br.edu.ifce.mn.ads.tasks.application.filter.FilterTaskInput;
import br.edu.ifce.mn.ads.tasks.application.filter.FilterTaskOutput;
import br.edu.ifce.mn.ads.tasks.application.update.UpdateTask;
import br.edu.ifce.mn.ads.tasks.application.update.UpdateTaskInput;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tasks")
public class TaskController {

    private final CreateTask createTask;
    private final UpdateTask updateTask;
    private final DeleteTask deleteTask;
    private final FilterTask filterTask;

    public TaskController(
            CreateTask createTask,
            UpdateTask updateTask,
            DeleteTask deleteTask,
            FilterTask filterTask
    ) {
        this.createTask = createTask;
        this.updateTask = updateTask;
        this.deleteTask = deleteTask;
        this.filterTask = filterTask;
    }

    @PostMapping
    void createTask(@RequestBody CreateTaskInput input) {
        createTask.execute(input);
    }

    @PutMapping("{task_id}")
    void updateTask(@PathVariable("task_id") Long taskId, @RequestBody UpdateTaskInput input) {
        updateTask.execute(taskId, input);
    }

    @DeleteMapping("{task_id}")
    void deleteTask(@PathVariable("task_id") Long taskId) {
        deleteTask.execute(taskId);
    }

    @GetMapping
    List<FilterTaskOutput> filterTasks() {
        return filterTask.execute(new FilterTaskInput());
    }
}


