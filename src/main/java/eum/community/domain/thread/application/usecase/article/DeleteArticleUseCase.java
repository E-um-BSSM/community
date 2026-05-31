package eum.community.domain.thread.application.usecase.article;

import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.ArticleRepository;
import eum.community.domain.thread.entity.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteArticleUseCase {
    private final ArticleRepository articleRepository;

    @Transactional
    public void delete(Long id, String userId) {
        Article article = articleRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!article.getCreatedBy().equals(userId)) throw new SecurityException("Cannot delete another user's article");
        articleRepository.delete(article);
    }
}
