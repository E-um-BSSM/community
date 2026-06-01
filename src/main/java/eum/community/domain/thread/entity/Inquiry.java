package eum.community.domain.thread.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "inquiries")
@DiscriminatorValue("INQUIRY")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Inquiry extends BaseThread {

    @Column(name = "inquiry_type", nullable = false)
    private String inquiryType;

    @Column(nullable = false)
    @Builder.Default
    private String status = "pending";

    @Column(name = "admin_response", columnDefinition = "text")
    private String adminResponse;

    @Column(name = "responded_at")
    private LocalDateTime respondedAt;

    @Column(name = "responded_by")
    private String respondedBy;

    public void update(String title, String content, String inquiryType) {
        updateBase(title, content);
        this.inquiryType = inquiryType;
    }

    public void respond(String adminResponse, String adminId) {
        this.adminResponse = adminResponse;
        this.respondedBy = adminId;
        this.respondedAt = LocalDateTime.now();
        this.status = "resolved";
    }
}
