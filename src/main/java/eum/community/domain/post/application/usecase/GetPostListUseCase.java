package eum.community.domain.post.application.usecase;

import eum.community.domain.post.application.dto.response.PostListResponse;
import eum.community.domain.post.application.dto.response.PostResponse;
import eum.community.domain.post.application.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetPostListUseCase {

    private final PostRepository postRepository;

    @Transactional(readOnly = true)
    public PostListResponse getList() {
        List<PostResponse> posts = postRepository.findAllByDraftFalseOrderByCreatedAtDesc()
                .stream()
                .map(PostResponse::from)
                .toList();
        return new PostListResponse(posts);
    }
}
