package eum.community.domain.thread.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record InquiryRespondRequest(
        @NotBlank(message = "응답 내용은 필수입니다.")
        String response
) {
}
