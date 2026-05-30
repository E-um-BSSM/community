package eum.community.domain.comment.application.usecase;

import eum.community.domain.comment.application.dto.request.CommentRequest;
import eum.community.domain.comment.application.dto.response.CommentResponse;
import eum.community.domain.comment.application.exception.CommentNotFoundException;
import eum.community.domain.comment.application.repository.CommentRepository;
import eum.community.domain.comment.entity.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateCommentUseCase {

    private final CommentRepository commentRepository;

    @Transactional
    public CommentResponse update(Long commentId, CommentRequest request, String userId) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(CommentNotFoundException::new);
        if (!comment.getUserId().equals(userId)) {
            throw new SecurityException("Cannot modify another user's comment");
        }
        comment.updateBody(request.body());
        return CommentResponse.from(comment);
    }
}
