package eum.community.domain.thread.application.usecase.article;

import eum.community.domain.thread.application.dto.request.ArticleRequest;
import eum.community.domain.thread.application.dto.response.ArticleResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.ArticleRepository;
import eum.community.domain.thread.entity.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateArticleUseCase {
    private final ArticleRepository articleRepository;

    @Transactional
    public ArticleResponse update(Long id, ArticleRequest request, String userId) {
        Article article = articleRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        if (!article.getCreatedBy().equals(userId)) throw new SecurityException("Cannot modify another user's article");
        article.update(request.title(), request.content(), request.status() != null ? request.status() : article.getStatus());
        return ArticleResponse.from(article);
    }
}
