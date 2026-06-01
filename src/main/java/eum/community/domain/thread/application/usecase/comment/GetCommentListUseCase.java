package eum.community.domain.thread.application.usecase.comment;

import eum.community.domain.thread.application.dto.response.CommentResponse;
import eum.community.domain.thread.application.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetCommentListUseCase {
    private final CommentRepository commentRepository;

    @Transactional(readOnly = true)
    public List<CommentResponse> getList(Long threadId) {
        return commentRepository.findByThreadIdOrderByCreatedAtAsc(threadId).stream()
                .map(CommentResponse::from).toList();
    }
}
