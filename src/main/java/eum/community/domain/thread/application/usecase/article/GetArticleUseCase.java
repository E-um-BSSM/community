package eum.community.domain.thread.application.usecase.article;

import eum.community.domain.thread.application.dto.response.ArticleResponse;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.ArticleRepository;
import eum.community.domain.thread.entity.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetArticleUseCase {
    private final ArticleRepository articleRepository;

    @Transactional
    public ArticleResponse get(Long id) {
        Article article = articleRepository.findById(id).orElseThrow(ThreadNotFoundException::new);
        article.incrementViewCount();
        return ArticleResponse.from(article);
    }
}
