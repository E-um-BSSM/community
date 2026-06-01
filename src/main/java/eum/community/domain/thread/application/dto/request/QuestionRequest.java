package eum.community.domain.thread.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record QuestionRequest(
        @NotBlank String title,
        @NotBlank String content
) {}
