package eum.community.domain.comment.application.usecase;

import eum.community.domain.comment.application.exception.CommentNotFoundException;
import eum.community.domain.comment.application.repository.CommentRepository;
import eum.community.domain.comment.entity.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteCommentUseCase {

    private final CommentRepository commentRepository;

    @Transactional
    public void delete(Long commentId, String userId) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(CommentNotFoundException::new);
        if (!comment.getUserId().equals(userId)) {
            throw new SecurityException("Cannot delete another user's comment");
        }
        commentRepository.delete(comment);
    }
}
