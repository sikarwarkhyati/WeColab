package com.backend.WeColab.controller;

import com.backend.WeColab.dto.MoveCardRequest;
import com.backend.WeColab.dto.CardRequest;
import com.backend.WeColab.dto.CardResponse;
import com.backend.WeColab.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CardController {

    private final CardService taskService;

    @PostMapping("/boards/{boardId}/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse addTask(
            @PathVariable Long boardId,
            @RequestBody @Valid CardRequest request) {
        return taskService.addTask(boardId, request);
    }

    @PatchMapping("/tasks/{taskId}/move")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void moveTask(
            @PathVariable Long taskId,
            @RequestBody MoveCardRequest request) {
        taskService.moveTask(taskId, request.toBoardId());
    }
}
