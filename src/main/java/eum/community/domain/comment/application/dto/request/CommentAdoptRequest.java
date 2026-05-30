package eum.community.domain.comment.application.dto.request;

import jakarta.validation.constraints.NotNull;

public record CommentAdoptRequest(@NotNull Boolean isAdopted) {
}
