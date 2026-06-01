package eum.community.domain.thread.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.community.domain.thread.entity.Inquiry;

import java.time.LocalDateTime;

public record InquiryResponse(
        Long id,
        String title,
        String content,
        @JsonProperty("inquiry_type") String inquiryType,
        String status,
        @JsonProperty("admin_response") String adminResponse,
        @JsonProperty("responded_at") LocalDateTime respondedAt,
        @JsonProperty("responded_by") String respondedBy,
        @JsonProperty("created_by") String createdBy,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {
    public static InquiryResponse from(Inquiry i) {
        return new InquiryResponse(i.getId(), i.getTitle(), i.getContent(), i.getInquiryType(),
                i.getStatus(), i.getAdminResponse(), i.getRespondedAt(), i.getRespondedBy(),
                i.getCreatedBy(), i.getCreatedAt(), i.getUpdatedAt());
    }
}
