package eum.community.domain.thread.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record InquiryRequest(
        @NotBlank String title,
        @NotBlank String content,
        @NotBlank @JsonProperty("inquiry_type") String inquiryType
) {}
