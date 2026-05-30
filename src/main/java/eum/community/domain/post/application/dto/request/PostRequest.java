package eum.community.domain.post.application.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PostRequest(
        @NotBlank String title,
        @NotBlank String body,
        @NotNull List<String> tags,
        @NotNull Boolean draft
) {
}
