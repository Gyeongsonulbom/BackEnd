package com.library.gyeongsonulbom.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "info_images")
public class InfoImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    @Comment(value = "이미지 PK")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "info_id", nullable = false)
    @Comment(value = "도움말 PK (FK)")
    private Info info;

    @Column(name = "image_url", nullable = false)
    @Comment(value = "이미지 파일 경로 또는 URL")
    private String imageUrl;
}
