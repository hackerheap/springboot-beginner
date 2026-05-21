package com.learn.springboot.level07;

import java.util.List;

import org.springframework.stereotype.Service;

/**
 * Plain business logic — and easy to unit-test because every dependency
 * (just the repository here) arrives through the constructor and can be mocked.
 */
@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> findAll() {
        return repository.findAll();
    }

    public Task findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task create(String title) {
        return repository.save(new Task(title));
    }

    public Task markDone(Long id) {
        Task task = findById(id);
        task.setDone(true);
        return repository.save(task);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
