package eum.community.domain.comment.application.usecase;

import eum.community.domain.comment.application.dto.request.CommentAdoptRequest;
import eum.community.domain.comment.application.dto.response.CommentResponse;
import eum.community.domain.comment.application.exception.CommentNotFoundException;
import eum.community.domain.comment.application.repository.CommentRepository;
import eum.community.domain.comment.entity.Comment;
import eum.community.domain.post.application.exception.PostNotFoundException;
import eum.community.domain.post.application.repository.PostRepository;
import eum.community.domain.post.entity.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdoptCommentUseCase {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    @Transactional
    public CommentResponse adopt(Long commentId, CommentAdoptRequest request, String userId) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(CommentNotFoundException::new);

        Post post = postRepository.findById(comment.getPostId()).orElseThrow(PostNotFoundException::new);
        if (!post.getAuthorId().equals(userId)) {
            throw new SecurityException("Only the post author can adopt a comment");
        }

        comment.adopt(request.isAdopted());
        return CommentResponse.from(comment);
    }
}
