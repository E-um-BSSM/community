package eum.community.domain.post.application.usecase;

import eum.community.domain.post.application.dto.request.PostRequest;
import eum.community.domain.post.application.dto.response.PostResponse;
import eum.community.domain.post.application.exception.PostNotFoundException;
import eum.community.domain.post.application.repository.PostRepository;
import eum.community.domain.post.entity.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdatePostUseCase {

    private final PostRepository postRepository;

    @Transactional
    public PostResponse update(Long postId, PostRequest request, String userId) {
        Post post = postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
        if (!post.getAuthorId().equals(userId)) {
            throw new SecurityException("Cannot modify another user's post");
        }
        post.update(request.title(), request.body(), request.tags(), request.draft());
        return PostResponse.from(post);
    }
}
