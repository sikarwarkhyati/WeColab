package com.backend.WeColab.dto;

import java.util.List;

public record BoardResponse(
        Long id,
        String title,
        String color,
        String description,
        List<TaskResponse> tasks
) {}
