package com.example.todolist.service;

import com.example.todolist.dto.TaskDTO;
import com.example.todolist.module.Task;
import com.example.todolist.exception.TaskNotFoundException;
import com.example.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task addTask(TaskDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        return repository.save(task);
    }

    public void toggleTask(Long id) {
        Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        task.setCompleted(!task.isCompleted());
        repository.save(task);
    }

    public void deleteTask(Long id) {
        if (!repository.existsById(id)) throw new TaskNotFoundException(id);
        repository.deleteById(id);
    }
}
