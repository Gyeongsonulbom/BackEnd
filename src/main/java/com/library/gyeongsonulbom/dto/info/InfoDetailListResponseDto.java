package com.library.gyeongsonulbom.dto.info;

import com.library.gyeongsonulbom.entity.Info;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.format.DateTimeFormatter;

@Getter
@Setter
@Builder
public class InfoDetailListResponseDto {
    private Long infoId;
    private String infoName;
    private String infoContent;
    private String createdAt;
    private String infoWriterName;
    private int infoViews;

    public static InfoDetailListResponseDto from(Info info) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M월 d일");
        String formattedDate = info.getCreatedAt().toLocalDate().format(formatter);

        return InfoDetailListResponseDto.builder()
                .infoId(info.getId())
                .infoName(info.getInfoName())
                .infoContent(info.getInfoContent())
                .createdAt(formattedDate)
                .infoWriterName(info.getUserId().getUserName())
                .infoViews(info.getInfoViews())
                .build();
    }
}
