package com.backend.WeColab.service;

import com.backend.WeColab.dto.CardRequest;
import com.backend.WeColab.dto.CardResponse;
import com.backend.WeColab.entity.Board;
import com.backend.WeColab.entity.BoardList;
import com.backend.WeColab.entity.Card;
import com.backend.WeColab.repository.BoardListRepository;
import com.backend.WeColab.repository.BoardRepository;
import com.backend.WeColab.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository taskRepository;
    private final BoardRepository boardRepository;
    private final BoardListRepository boardListRepository;

    // The frontend still addresses cards by board, so a card added to a board goes into
    // that board's first list (one is created if the board has none yet).
    @Transactional
    public CardResponse addTask(Long boardId, CardRequest request) {
        BoardList list = defaultListFor(boardId);
        Card task = Card.builder()
                .title(request.title())
                .boardList(list)
                .build();
        Card saved = taskRepository.save(task);
        return new CardResponse(saved.getId(), saved.getTitle());
    }

    @Transactional
    public void moveTask(Long taskId, Long toBoardId) {
        Card task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        task.setBoardList(defaultListFor(toBoardId));
        taskRepository.save(task);
    }

    private BoardList defaultListFor(Long boardId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
        return boardListRepository.findByBoardIdOrderByPositionAsc(boardId).stream()
                .findFirst()
                .orElseGet(() -> boardListRepository.save(BoardList.builder()
                        .name("To Do")
                        .position(0)
                        .board(board)
                        .build()));
    }
}
