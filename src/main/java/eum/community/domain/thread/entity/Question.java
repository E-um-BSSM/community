package eum.community.domain.thread.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "questions")
@DiscriminatorValue("QUESTION")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Question extends BaseThread {

    @Column(name = "is_resolved", nullable = false)
    @Builder.Default
    private Boolean isResolved = false;

    @Column(name = "accepted_answer_id")
    private Long acceptedAnswerId;

    @Column(name = "bounty_points", nullable = false)
    @Builder.Default
    private Integer bountyPoints = 0;

    @Column(name = "view_count", nullable = false)
    @Builder.Default
    private Integer viewCount = 0;

    public void update(String title, String content) {
        updateBase(title, content);
    }

    public void acceptAnswer(Long commentId) {
        this.acceptedAnswerId = commentId;
        this.isResolved = true;
    }

    public void incrementViewCount() {
        this.viewCount++;
    }
}
