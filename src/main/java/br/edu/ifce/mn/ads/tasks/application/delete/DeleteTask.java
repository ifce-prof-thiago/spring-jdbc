package br.edu.ifce.mn.ads.tasks.application.delete;

import br.edu.ifce.mn.ads.tasks.infra.TaskRepository;
import org.springframework.stereotype.Component;

@Component
public class DeleteTask {

    private final TaskRepository repository;

    public DeleteTask(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(Long taskId) {
        repository.deleteById(taskId);
    }
}
