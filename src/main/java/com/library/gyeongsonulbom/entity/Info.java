package com.library.gyeongsonulbom.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Builder
@Table(name="info")
public class Info {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    @Comment(value = "도움말 PK")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonManagedReference
    @Comment(value = "유저 Pk")
    private User userId;

    @Column(name = "info_name", length = 50, nullable = false)
    @Comment(value = "도움말 제목")
    private String infoName;

    @Column(name = "info_content", nullable = false)
    @Comment(value = "도움말 설명")
    private String infoContent;

    @Column(name = "info_views", nullable = false)
    @Comment(value = "도움말 조회수")
    private Integer infoViews;

    @OneToMany(mappedBy = "info", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InfoImage> images = new ArrayList<>();

    @Column(name= "created_at", nullable = false)
    @Comment(value = "도움말 생성 날짜")
    private LocalDateTime createdAt;

    @Column(name= "updated_at", nullable = false)
    @Comment(value = "도움말 수정 날짜")
    private LocalDateTime updatedAt;

    @Column(name= "deleted_at")
    @Comment(value = "도움말 삭제 날짜")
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
