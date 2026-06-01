package eum.community.domain.thread.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.community.domain.thread.entity.Article;

import java.time.LocalDateTime;

public record ArticleResponse(
        Long id,
        String title,
        String content,
        String status,
        @JsonProperty("view_count") Integer viewCount,
        @JsonProperty("created_by") String createdBy,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {
    public static ArticleResponse from(Article a) {
        return new ArticleResponse(a.getId(), a.getTitle(), a.getContent(), a.getStatus(),
                a.getViewCount(), a.getCreatedBy(), a.getCreatedAt(), a.getUpdatedAt());
    }
}
