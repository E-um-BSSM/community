package eum.community.domain.thread.application.repository;

import eum.community.domain.thread.entity.Inquiry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findAllByOrderByCreatedAtDesc();
    Page<Inquiry> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
