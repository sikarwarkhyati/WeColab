package com.backend.WeColab.repository;

import com.backend.WeColab.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByBoardIdOrderByCreatedAtAsc(Long boardId);
}
