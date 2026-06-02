package eum.community.domain.thread.application.usecase.comment;

import eum.community.domain.thread.application.dto.response.CommentResponse;
import eum.community.domain.thread.application.repository.CommentRepository;
import eum.community.global.dto.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetCommentListUseCase {
    private final CommentRepository commentRepository;

    @Transactional(readOnly = true)
    public PagedResponse<CommentResponse> getList(Long threadId, int page, int size) {
        return PagedResponse.from(
                commentRepository.findByThreadIdOrderByCreatedAtAsc(threadId, PageRequest.of(page, size))
                        .map(CommentResponse::from)
        );
    }
}
