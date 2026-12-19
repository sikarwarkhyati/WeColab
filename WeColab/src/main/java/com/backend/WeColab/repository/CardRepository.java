package com.backend.WeColab.repository;

import com.backend.WeColab.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByBoardListIdOrderByCreatedAtAsc(Long listId);

    // All cards on a board, across its lists (Card.boardList -> BoardList.board -> Board.id).
    List<Card> findByBoardListBoardIdOrderByCreatedAtAsc(Long boardId);
}
