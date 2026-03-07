package br.edu.ifce.mn.ads.tasks.application.update;

import br.edu.ifce.mn.ads.tasks.infra.Task;
import br.edu.ifce.mn.ads.tasks.infra.TaskRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UpdateTask {

    private final TaskRepository repository;

    public UpdateTask(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(Long taskId, UpdateTaskInput input) {
        final var task = new Task(
                taskId,
                input.name(),
                input.isCompleted(),
                LocalDateTime.now() // TODO: Fix createdAt when update task
        );
        repository.save(task);
    }
}
