package com.example.taskmanager;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository repo;
    public TaskService(TaskRepository repo) { this.repo = repo; }
    public List<Task> findAll() { return repo.findAll(); }
    public Task findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Task not found: " + id));
    }
    public Task create(Task t) { return repo.save(t); }
    public Task update(Long id, Task in) {
        Task t = findById(id);
        t.setTitle(in.getTitle());
        t.setDescription(in.getDescription());
        t.setCompleted(in.isCompleted());
        return repo.save(t);
    }
    public void delete(Long id) { repo.delete(findById(id)); }
}
