package eum.community.domain.thread.application.repository;

import eum.community.domain.thread.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findAllByOrderByCreatedAtDesc();
    Page<Article> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
