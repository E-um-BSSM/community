package eum.community.domain.thread.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "articles")
@DiscriminatorValue("ARTICLE")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Article extends BaseThread {

    @Column(nullable = false)
    @Builder.Default
    private String status = "published";

    @Column(name = "view_count", nullable = false)
    @Builder.Default
    private Integer viewCount = 0;

    public void update(String title, String content, String status) {
        updateBase(title, content);
        this.status = status;
    }

    public void incrementViewCount() {
        this.viewCount++;
    }
}
