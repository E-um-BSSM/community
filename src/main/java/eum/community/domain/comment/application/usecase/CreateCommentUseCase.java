package eum.community.domain.comment.application.usecase;

import eum.community.domain.comment.application.dto.request.CommentRequest;
import eum.community.domain.comment.application.dto.response.CommentResponse;
import eum.community.domain.comment.application.repository.CommentRepository;
import eum.community.domain.comment.entity.Comment;
import eum.community.domain.post.application.exception.PostNotFoundException;
import eum.community.domain.post.application.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateCommentUseCase {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    @Transactional
    public CommentResponse create(Long postId, CommentRequest request, String userId) {
        if (!postRepository.existsById(postId)) {
            throw new PostNotFoundException();
        }
        Comment comment = Comment.builder()
                .postId(postId)
                .userId(userId)
                .body(request.body())
                .build();
        return CommentResponse.from(commentRepository.save(comment));
    }
}
