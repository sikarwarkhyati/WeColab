package com.backend.WeColab.controller;

import com.backend.WeColab.dto.MoveTaskRequest;
import com.backend.WeColab.dto.TaskRequest;
import com.backend.WeColab.dto.TaskResponse;
import com.backend.WeColab.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/boards/{boardId}/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse addTask(
            @PathVariable Long boardId,
            @RequestBody @Valid TaskRequest request) {
        return taskService.addTask(boardId, request);
    }

    @PatchMapping("/tasks/{taskId}/move")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void moveTask(
            @PathVariable Long taskId,
            @RequestBody MoveTaskRequest request) {
        taskService.moveTask(taskId, request.toBoardId());
    }
}
