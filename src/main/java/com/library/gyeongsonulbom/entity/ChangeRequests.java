package com.library.gyeongsonulbom.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.library.gyeongsonulbom.common.ChangeRequestsStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Builder
@Table(name="change_requests")
public class ChangeRequests {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    @Comment(value = "변경 요청 PK")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_user_id", nullable = false)
    @JsonManagedReference
    @Comment(value = "변경 요청한 유저 Pk")
    private User toUserId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_user_id", nullable = false)
    @JsonManagedReference
    @Comment(value = "변경할 유저 Pk")
    private User fromUserId;

    @Column(name = "change_requests_date", nullable = false)
    @Comment(value = "변경 요청 날짜")
    private LocalDate changeRequestsDate;

    @Column(name = "change_requests_reason", nullable = false)
    @Comment(value = "변경 요청 사유")
    private String changeRequestsReason;

    @Column(name = "change_requests_status", nullable = false)
    @Comment(value = "변경 요청 상태")
    @Enumerated(EnumType.STRING)
    private ChangeRequestsStatus changeRequestsStatus;

    @Column(name= "created_at", nullable = false)
    @Comment(value = "변경 요청 생성 날짜")
    private LocalDateTime createdAt;

    @Column(name= "updated_at", nullable = false)
    @Comment(value = "변경 요청 수정 날짜")
    private LocalDateTime updatedAt;

    @Column(name= "deleted_at")
    @Comment(value = "변경 요청 삭제 날짜")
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
