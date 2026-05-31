package eum.community.domain.thread.application.usecase.comment;

import eum.community.domain.thread.application.dto.request.CommentRequest;
import eum.community.domain.thread.application.dto.response.CommentResponse;
import eum.community.domain.thread.application.exception.CommentNotFoundException;
import eum.community.domain.thread.application.repository.CommentRepository;
import eum.community.domain.thread.entity.Comment;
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
        if (!comment.getCreatedBy().equals(userId)) throw new SecurityException("Cannot modify another user's comment");
        comment.updateContent(request.content());
        return CommentResponse.from(comment);
    }
}
