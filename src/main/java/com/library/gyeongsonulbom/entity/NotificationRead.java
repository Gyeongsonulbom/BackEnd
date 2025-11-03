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
@Table(name="notification_read")
public class NotificationRead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    @Comment(value = "알림 읽음 PK")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonManagedReference
    @Comment(value = "유저 Pk")
    private User userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "notification_id", nullable = false)
    @JsonManagedReference
    @Comment(value = "알림 Pk")
    private Notification notificationId;

    @Column(name = "notification_read_at", nullable = false)
    @Comment(value = "알림 읽음 날짜")
    private LocalDateTime notificationReadAt;

    @Column(name= "created_at", nullable = false)
    @Comment(value = "알림 읽음 생성 날짜")
    private LocalDateTime createdAt;

    @Column(name= "updated_at", nullable = false)
    @Comment(value = "알림 읽음 수정 날짜")
    private LocalDateTime updatedAt;

    @Column(name= "deleted_at")
    @Comment(value = "알림 읽음 삭제 날짜")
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
