package com.example.taskapi.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateTaskRequest(

    @NotBlank
    String title

) {}