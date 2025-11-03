package com.library.gyeongsonulbom.entity;

import com.library.gyeongsonulbom.common.Day;
import com.library.gyeongsonulbom.common.Role;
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
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    @Comment(value = "유저 PK")
    private Long id;

    @Column(name = "user_id", unique = true, length = 100, nullable = false)
    @Comment(value = "유저 아이디")
    private String userId;

    @Column(name = "user_password", length = 100, nullable = false)
    @Comment(value = "유저 비밀번호")
    private String userPassword;

    @Column(name = "user_name", length = 100, nullable = false)
    @Comment(value = "유저 이름")
    private String userName;

    @Column(name = "user_grade", length = 100, nullable = false)
    @Comment(value = "유저 학년")
    private Integer userGrade;

    @Column(name = "user_class", length = 100, nullable = false)
    @Comment(value = "유저 반")
    private Integer userClass;

    @Column(name = "user_num", length = 100, nullable = false)
    @Comment(value = "유저 번호")
    private Integer userNum;

    @Column(name = "user_day", length = 100, nullable = false)
    @Comment(value = "유저 담당 요일")
    @Enumerated(EnumType.STRING)
    private Day userDay;

    @Column(name = "role", length = 100, nullable = false)
    @Comment(value = "유저 권한")
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "expo_push_token")
    @Comment(value = "유저 푸시 알림 토큰2")
    private String expoPushToken;

    @Column(name= "created_at", nullable = false)
    @Comment(value = "유저 생성 날짜")
    private LocalDateTime createdAt;

    @Column(name= "updated_at", nullable = false)
    @Comment(value = "유저 수정 날짜")
    private LocalDateTime updatedAt;

    @Column(name= "deleted_at")
    @Comment(value = "유저 탈퇴 날짜")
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
