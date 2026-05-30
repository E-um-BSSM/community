package eum.community.domain.comment.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.community.domain.comment.entity.Comment;

import java.time.LocalDateTime;

public record CommentResponse(
        @JsonProperty("post_id") Long postId,
        @JsonProperty("user_id") String userId,
        String body,
        @JsonProperty("is_adopted") Boolean isAdopted,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {
    public static CommentResponse from(Comment c) {
        return new CommentResponse(c.getPostId(), c.getUserId(), c.getBody(), c.getIsAdopted(), c.getCreatedAt(), c.getUpdatedAt());
    }
}
