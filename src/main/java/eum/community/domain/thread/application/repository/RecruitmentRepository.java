package eum.community.domain.thread.application.repository;

import eum.community.domain.thread.entity.Recruitment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecruitmentRepository extends JpaRepository<Recruitment, Long> {
    List<Recruitment> findAllByOrderByCreatedAtDesc();
    Page<Recruitment> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
