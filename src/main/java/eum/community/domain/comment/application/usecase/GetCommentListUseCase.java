package eum.community.domain.comment.application.usecase;

import eum.community.domain.comment.application.dto.response.CommentListResponse;
import eum.community.domain.comment.application.dto.response.CommentResponse;
import eum.community.domain.comment.application.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetCommentListUseCase {

    private final CommentRepository commentRepository;

    @Transactional(readOnly = true)
    public CommentListResponse getList(Long postId) {
        List<CommentResponse> comments = commentRepository.findByPostIdOrderByCreatedAtAsc(postId)
                .stream()
                .map(CommentResponse::from)
                .toList();
        return new CommentListResponse(comments);
    }
}
