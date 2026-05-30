package eum.community.domain.post.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.community.domain.post.entity.Post;

import java.time.LocalDateTime;
import java.util.List;

public record PostResponse(
        @JsonProperty("post_id") Long postId,
        @JsonProperty("author_id") String authorId,
        String title,
        String body,
        List<String> tags,
        Boolean draft,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {
    public static PostResponse from(Post p) {
        return new PostResponse(
                p.getId(), p.getAuthorId(), p.getTitle(), p.getBody(),
                p.getTags(), p.getDraft(), p.getCreatedAt(), p.getUpdatedAt()
        );
    }
}
