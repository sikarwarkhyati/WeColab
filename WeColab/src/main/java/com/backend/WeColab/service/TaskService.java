package com.backend.WeColab.service;

import com.backend.WeColab.dto.TaskRequest;
import com.backend.WeColab.dto.TaskResponse;
import com.backend.WeColab.entity.Board;
import com.backend.WeColab.entity.Task;
import com.backend.WeColab.repository.BoardRepository;
import com.backend.WeColab.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final BoardRepository boardRepository;

    @Transactional
    public TaskResponse addTask(Long boardId, TaskRequest request) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
        Task task = Task.builder()
                .title(request.title())
                .board(board)
                .build();
        Task saved = taskRepository.save(task);
        return new TaskResponse(saved.getId(), saved.getTitle());
    }

    @Transactional
    public void moveTask(Long taskId, Long toBoardId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        Board target = boardRepository.findById(toBoardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Target board not found"));
        task.setBoard(target);
        taskRepository.save(task);
    }
}
