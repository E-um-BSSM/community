package eum.community.domain.thread.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record RecruitmentRequest(
        @NotBlank String title,
        @NotBlank String content,
        @JsonProperty("classroom_id") Long classroomId,
        @NotNull @JsonProperty("max_participants") Integer maxParticipants,
        @NotNull @JsonProperty("goal_participants") Integer goalParticipants,
        LocalDateTime deadline
) {}
