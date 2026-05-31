package eum.community.domain.thread.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.community.domain.thread.entity.Recruitment;

import java.time.LocalDateTime;

public record RecruitmentResponse(
        Long id,
        String title,
        String content,
        @JsonProperty("classroom_id") Long classroomId,
        @JsonProperty("max_participants") Integer maxParticipants,
        @JsonProperty("goal_participants") Integer goalParticipants,
        @JsonProperty("current_participants") Integer currentParticipants,
        @JsonProperty("recruitment_status") String recruitmentStatus,
        LocalDateTime deadline,
        @JsonProperty("created_by") String createdBy,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {
    public static RecruitmentResponse from(Recruitment r) {
        return new RecruitmentResponse(r.getId(), r.getTitle(), r.getContent(), r.getClassroomId(),
                r.getMaxParticipants(), r.getGoalParticipants(), r.getCurrentParticipants(),
                r.getRecruitmentStatus(), r.getDeadline(), r.getCreatedBy(), r.getCreatedAt(), r.getUpdatedAt());
    }
}
