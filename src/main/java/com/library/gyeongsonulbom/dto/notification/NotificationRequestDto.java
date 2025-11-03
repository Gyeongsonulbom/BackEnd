package com.library.gyeongsonulbom.dto.notification;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class NotificationRequestDto {
    private Long userId;
    private String title;
    private String content;
    private String createdAt;
}
