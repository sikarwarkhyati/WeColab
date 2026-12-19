package com.backend.WeColab.repository;

import com.backend.WeColab.entity.CardLabel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CardLabelRepository extends JpaRepository<CardLabel, Long> {
    List<CardLabel> findByCardId(Long cardId);

    Optional<CardLabel> findByCardIdAndLabelLabelId(Long cardId, Long labelId);
}
