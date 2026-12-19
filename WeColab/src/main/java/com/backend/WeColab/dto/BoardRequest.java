package com.backend.WeColab.dto;

import com.backend.WeColab.entity.BoardRole;

import jakarta.validation.constraints.NotBlank;

public record BoardRequest(
                @NotBlank(message = "Title is required") String title,
                String color,
                String description) {
}