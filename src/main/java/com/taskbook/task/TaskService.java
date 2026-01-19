package com.taskbook.task;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> list(String sortKey) {
        Sort sort = Sort.by(Sort.Direction.ASC, "createdAt");
        if ("due".equals(sortKey)) {
            sort = Sort.by(Sort.Direction.ASC, "dueDate").and(Sort.by(Sort.Direction.ASC, "createdAt"));
        }
        return repository.findAll(sort);
    }

    public Optional<Task> find(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Task save(Task task) {
        return repository.save(task);
    }

    @Transactional
    public void toggleCompleted(Long id) {
        Task task = repository.findById(id).orElseThrow();
        task.setCompleted(!task.isCompleted());
    }
}
