package eum.community.domain.thread.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "recruitments")
@DiscriminatorValue("RECRUITMENT")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Recruitment extends BaseThread {

    @Column(name = "classroom_id")
    private Long classroomId;

    @Column(name = "max_participants", nullable = false)
    private Integer maxParticipants;

    @Column(name = "goal_participants", nullable = false)
    private Integer goalParticipants;

    @Column(name = "current_participants", nullable = false)
    @Builder.Default
    private Integer currentParticipants = 0;

    @Column(name = "recruitment_status", nullable = false)
    @Builder.Default
    private String recruitmentStatus = "open";

    @Column(name = "deadline")
    private LocalDateTime deadline;

    public void update(String title, String content, Integer maxParticipants, Integer goalParticipants, LocalDateTime deadline) {
        updateBase(title, content);
        this.maxParticipants = maxParticipants;
        this.goalParticipants = goalParticipants;
        this.deadline = deadline;
    }

    public void updateStatus(String status) {
        this.recruitmentStatus = status;
    }
}
