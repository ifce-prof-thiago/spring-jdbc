package br.edu.ifce.mn.ads.tasks.application.filter;

import br.edu.ifce.mn.ads.tasks.infra.TaskRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FilterTask {

    private final TaskRepository repository;

    public FilterTask(TaskRepository repository) {
        this.repository = repository;
    }

    public List<FilterTaskOutput> execute(FilterTaskInput input) {
        final var tasks = repository.findAll();
        final var filterTasks = new ArrayList<FilterTaskOutput>();
        for (final var task : tasks) {
            filterTasks.add(
                    new FilterTaskOutput(
                            task.id(),
                            task.name(),
                            task.isCompleted(),
                            task.createdAt()
                    ));
        }
        return filterTasks;
    }
}
