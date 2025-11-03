package com.library.gyeongsonulbom.entity;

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
@Table(name="qr_session")
public class QrSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    @Comment(value = "QR 세션 PK")
    private Long id;

    @Column(name = "session_uuid", unique = true, length = 50, nullable = false)
    @Comment(value = "QR 세션 고유번호")
    private String sessionUuid;

    @Column(name = "session_started", nullable = false)
    @Comment(value = "QR 세션 시작 날짜")
    private LocalDateTime sessionStarted;

    @Column(name = "session_finshed", nullable = false)
    @Comment(value = "QR 세션 종료 날짜")
    private LocalDateTime sessionFinished;

    @Column(name= "created_at", nullable = false)
    @Comment(value = "QR 세션 생성 날짜")
    private LocalDateTime createdAt;

    @Column(name= "updated_at", nullable = false)
    @Comment(value = "QR 세션 수정 날짜")
    private LocalDateTime updatedAt;

    @Column(name= "deleted_at")
    @Comment(value = "QR 세션 삭제 날짜")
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
