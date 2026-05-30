package eum.community.domain.comment.application.dto.response;

import java.util.List;

public record CommentListResponse(List<CommentResponse> comments) {
}
