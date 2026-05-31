package eum.community.domain.thread.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.community.domain.thread.entity.Question;

import java.time.LocalDateTime;

public record QuestionResponse(
        Long id,
        String title,
        String content,
        @JsonProperty("is_resolved") Boolean isResolved,
        @JsonProperty("accepted_answer_id") Long acceptedAnswerId,
        @JsonProperty("bounty_points") Integer bountyPoints,
        @JsonProperty("view_count") Integer viewCount,
        @JsonProperty("created_by") String createdBy,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {
    public static QuestionResponse from(Question q) {
        return new QuestionResponse(q.getId(), q.getTitle(), q.getContent(), q.getIsResolved(),
                q.getAcceptedAnswerId(), q.getBountyPoints(), q.getViewCount(),
                q.getCreatedBy(), q.getCreatedAt(), q.getUpdatedAt());
    }
}
