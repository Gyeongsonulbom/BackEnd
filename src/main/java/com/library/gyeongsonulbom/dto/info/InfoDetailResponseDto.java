package com.library.gyeongsonulbom.dto.info;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class InfoDetailResponseDto {
    private String infoName;
    private String infoContent;
    private String createdAt;
    private String infoWriterName;
    private int infoViews;
}
