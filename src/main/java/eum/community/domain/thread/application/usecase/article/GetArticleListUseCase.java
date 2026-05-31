package eum.community.domain.thread.application.usecase.article;

import eum.community.domain.thread.application.dto.response.ArticleResponse;
import eum.community.domain.thread.application.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetArticleListUseCase {
    private final ArticleRepository articleRepository;

    @Transactional(readOnly = true)
    public List<ArticleResponse> getList() {
        return articleRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(ArticleResponse::from).toList();
    }
}
