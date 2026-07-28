package com.example.taskapi.service;

import com.example.taskapi.dto.CreateTaskRequest;
import com.example.taskapi.dto.TaskResponse;
import com.example.taskapi.entity.Task;
import com.example.taskapi.exception.TaskNotFoundException;
import com.example.taskapi.mapper.TaskMapper;
import com.example.taskapi.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    public TaskService(TaskRepository repository, TaskMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<TaskResponse> getAllTasks() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public TaskResponse createTask(CreateTaskRequest request) {
        Task saved = repository.save(
                mapper.toEntity(request)
        );

        return mapper.toResponse(saved);
    }

    public TaskResponse getTaskById(Long id) {
        Task task = repository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException(id));

        return mapper.toResponse(task);
    }

    public TaskResponse updateTask(Long id, CreateTaskRequest request) {

        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        mapper.updateEntity(task, request);

        Task saved = repository.save(task);
        return mapper.toResponse(saved);
    }

    public void deleteTask(Long id) {

        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        repository.delete(task);
    }


}