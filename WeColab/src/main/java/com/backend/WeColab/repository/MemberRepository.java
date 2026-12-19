
package com.backend.WeColab.repository;

import com.backend.WeColab.entity.BoardRole;
import com.backend.WeColab.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    List<Member> findByBoardId(Long boardId);

    List<Member> findByUserId(Long userId);

    Optional<Member> findByBoardIdAndUserId(Long boardId, Long userId);

    List<Member> findByBoardIdAndRole(Long boardId, BoardRole role);
}
