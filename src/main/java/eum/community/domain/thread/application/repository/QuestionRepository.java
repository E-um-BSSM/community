package eum.community.domain.thread.application.repository;

import eum.community.domain.thread.entity.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findAllByOrderByCreatedAtDesc();
    Page<Question> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
