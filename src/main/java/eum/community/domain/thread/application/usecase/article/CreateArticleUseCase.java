package eum.community.domain.thread.application.usecase.article;

import eum.community.domain.thread.application.dto.request.ArticleRequest;
import eum.community.domain.thread.application.dto.response.ArticleResponse;
import eum.community.domain.thread.application.repository.ArticleRepository;
import eum.community.domain.thread.entity.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateArticleUseCase {
    private final ArticleRepository articleRepository;

    @Transactional
    public ArticleResponse create(ArticleRequest request, String userId) {
        Article article = Article.builder()
                .title(request.title())
                .content(request.content())
                .status(request.status() != null ? request.status() : "published")
                .createdBy(userId)
                .build();
        return ArticleResponse.from(articleRepository.save(article));
    }
}
