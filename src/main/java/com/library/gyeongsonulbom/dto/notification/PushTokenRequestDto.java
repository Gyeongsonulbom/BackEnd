package com.library.gyeongsonulbom.dto.notification;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PushTokenRequestDto {
    private Long userId;
    private String expoPushToken;
}
