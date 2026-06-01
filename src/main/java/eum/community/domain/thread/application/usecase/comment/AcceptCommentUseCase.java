package eum.community.domain.thread.application.usecase.comment;

import eum.community.domain.thread.application.dto.response.CommentResponse;
import eum.community.domain.thread.application.exception.CommentNotFoundException;
import eum.community.domain.thread.application.exception.ThreadNotFoundException;
import eum.community.domain.thread.application.repository.CommentRepository;
import eum.community.domain.thread.application.repository.QuestionRepository;
import eum.community.domain.thread.entity.Comment;
import eum.community.domain.thread.entity.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AcceptCommentUseCase {
    private final CommentRepository commentRepository;
    private final QuestionRepository questionRepository;

    @Transactional
    public CommentResponse accept(Long commentId, String userId) {
        Comment comment = commentRepository.findById(commentId).orElseThrow(CommentNotFoundException::new);
        Question question = questionRepository.findById(comment.getThreadId()).orElseThrow(ThreadNotFoundException::new);
        if (!question.getCreatedBy().equals(userId)) throw new SecurityException("Only the question author can accept an answer");
        comment.accept();
        question.acceptAnswer(commentId);
        return CommentResponse.from(comment);
    }
}
