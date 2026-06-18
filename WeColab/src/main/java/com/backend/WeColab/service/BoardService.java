package com.backend.WeColab.service;

import com.backend.WeColab.dto.BoardRequest;
import com.backend.WeColab.dto.BoardResponse;
import com.backend.WeColab.dto.TaskResponse;
import com.backend.WeColab.entity.Board;
import com.backend.WeColab.repository.BoardRepository;
import com.backend.WeColab.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;
    private final TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public List<BoardResponse> getAllBoards() {
        return boardRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public BoardResponse createBoard(BoardRequest request) {
        Board board = Board.builder()
                .title(request.title())
                .color(request.color())
                .description(request.description())
                .build();
        return toResponse(boardRepository.save(board));
    }

    @Transactional
    public void deleteBoard(Long id) {
        if (!boardRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found");
        }
        boardRepository.deleteById(id);
    }

    private BoardResponse toResponse(Board board) {
        List<TaskResponse> tasks = taskRepository
                .findByBoardIdOrderByCreatedAtAsc(board.getId())
                .stream()
                .map(t -> new TaskResponse(t.getId(), t.getTitle()))
                .toList();
        return new BoardResponse(
                board.getId(),
                board.getTitle(),
                board.getColor(),
                board.getDescription(),
                tasks
        );
    }
}
