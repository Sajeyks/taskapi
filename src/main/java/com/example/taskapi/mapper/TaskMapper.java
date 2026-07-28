package com.example.taskapi.mapper;

import com.example.taskapi.dto.TaskResponse;
import com.example.taskapi.entity.Task;
import com.example.taskapi.dto.CreateTaskRequest;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle()
        );
    }

    public Task toEntity(CreateTaskRequest request) {

        return Task.builder()
                .title(request.title())
                .build();

    }

    public void updateEntity(Task task,CreateTaskRequest request) {

        task.setTitle(request.title());

    }

}


