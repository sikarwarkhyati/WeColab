package com.backend.WeColab.dto;

import jakarta.validation.constraints.NotBlank;

public record CardRequest(
        @NotBlank(message = "Task title is required") String title
) {}
