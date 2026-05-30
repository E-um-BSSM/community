package eum.community.domain.post.application.usecase;

import eum.community.domain.post.application.exception.PostNotFoundException;
import eum.community.domain.post.application.repository.PostRepository;
import eum.community.domain.post.entity.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeletePostUseCase {

    private final PostRepository postRepository;

    @Transactional
    public void delete(Long postId, String userId) {
        Post post = postRepository.findById(postId).orElseThrow(PostNotFoundException::new);
        if (!post.getAuthorId().equals(userId)) {
            throw new SecurityException("Cannot delete another user's post");
        }
        postRepository.delete(post);
    }
}
