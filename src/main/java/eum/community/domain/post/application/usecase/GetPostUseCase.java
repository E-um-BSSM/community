package eum.community.domain.post.application.usecase;

import eum.community.domain.post.application.dto.response.PostResponse;
import eum.community.domain.post.application.exception.PostNotFoundException;
import eum.community.domain.post.application.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetPostUseCase {

    private final PostRepository postRepository;

    @Transactional(readOnly = true)
    public PostResponse get(Long postId) {
        return PostResponse.from(postRepository.findById(postId).orElseThrow(PostNotFoundException::new));
    }
}
