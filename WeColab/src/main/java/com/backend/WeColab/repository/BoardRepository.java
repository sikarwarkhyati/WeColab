package com.backend.WeColab.repository;

import com.backend.WeColab.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    // Board that contains the given list (Board.columns -> BoardList.id).
    Optional<Board> findByColumnsId(Long listId);

    // Boards owned by a user (Board.owner -> User.id).
    List<Board> findByOwnerId(Long userId);

    // Board that contains the given card (Board.columns -> BoardList.cards -> Card.id).
    Optional<Board> findByColumnsCardsId(Long cardId);
}
