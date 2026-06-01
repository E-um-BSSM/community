package eum.community.domain.thread.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.community.domain.thread.entity.Comment;

import java.time.LocalDateTime;

public record CommentResponse(
        Long id,
        @JsonProperty("thread_id") Long threadId,
        @JsonProperty("created_by") String createdBy,
        String content,
        @JsonProperty("is_accepted") Boolean isAccepted,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {
    public static CommentResponse from(Comment c) {
        return new CommentResponse(c.getId(), c.getThreadId(), c.getCreatedBy(),
                c.getContent(), c.getIsAccepted(), c.getCreatedAt(), c.getUpdatedAt());
    }
}
