package com.library.gyeongsonulbom.dto.notification;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.library.gyeongsonulbom.entity.Notification;
import com.library.gyeongsonulbom.entity.NotificationRead;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@Builder
public class NotificationDetailListResponseDto {
    private Long id;
    private String title;
    private String content;
    private String formattedDate;

    @JsonIgnore
    private LocalDateTime createdAt;
    private int isRead;

    public static NotificationDetailListResponseDto from(Notification notification, int isRead) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M월 d일");
        String formattedDate = notification.getCreatedAt().toLocalDate().format(formatter);

        return NotificationDetailListResponseDto.builder()
                .id(notification.getId())
                .title(notification.getNotificationName())
                .content(notification.getNotificationContent())
                .formattedDate(formattedDate)
                .createdAt(notification.getCreatedAt())
                .isRead(isRead)
                .build();
    }
}
