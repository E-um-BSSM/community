package eum.community.domain.thread.application.usecase.comment;

import eum.community.domain.thread.application.dto.request.CommentRequest;
import eum.community.domain.thread.application.dto.response.CommentResponse;
import eum.community.domain.thread.application.repository.CommentRepository;
import eum.community.domain.thread.entity.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateCommentUseCase {
    private final CommentRepository commentRepository;

    @Transactional
    public CommentResponse create(Long threadId, CommentRequest request, String userId) {
        Comment comment = Comment.builder()
                .threadId(threadId).createdBy(userId).content(request.content()).build();
        return CommentResponse.from(commentRepository.save(comment));
    }
}
