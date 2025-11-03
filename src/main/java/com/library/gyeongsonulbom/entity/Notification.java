package com.library.gyeongsonulbom.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Builder
@Table(name="notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    @Comment(value = "알림 PK")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonManagedReference
    @Comment(value = "유저 Pk")
    private User userId;

    @Column(name = "notification_name", nullable = false, length = 50)
    @Comment(value = "알림 제목")
    private String notificationName;

    @Column(name = "notification_content", nullable = false, length = 50)
    @Comment(value = "알림 내용")
    private String notificationContent;

    @Column(name= "created_at", nullable = false)
    @Comment(value = "알림 생성 날짜")
    private LocalDateTime createdAt;

    @Column(name= "updated_at", nullable = false)
    @Comment(value = "알림 수정 날짜")
    private LocalDateTime updatedAt;

    @Column(name= "deleted_at")
    @Comment(value = "알림 삭제 날짜")
    private LocalDateTime deletedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void softDelete() {
        this.deletedAt = LocalDateTime.now();
    }

}
