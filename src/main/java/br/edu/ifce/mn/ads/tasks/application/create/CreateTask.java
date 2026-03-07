package br.edu.ifce.mn.ads.tasks.application.create;

import br.edu.ifce.mn.ads.tasks.infra.Task;
import br.edu.ifce.mn.ads.tasks.infra.TaskRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CreateTask {

    private final TaskRepository repository;

    public CreateTask(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(CreateTaskInput input) {
        final var task = new Task(
                null,
                input.name(),
                input.isCompleted(),
                LocalDateTime.now()
        );
        repository.save(task);
    }
}
