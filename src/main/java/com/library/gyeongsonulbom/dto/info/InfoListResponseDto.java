package com.library.gyeongsonulbom.dto.info;

import com.library.gyeongsonulbom.entity.Info;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.format.DateTimeFormatter;

@Getter
@Setter
@Builder
public class InfoListResponseDto {
    private Long infoId;
    private String infoName;
    private String infoContent;
    private String createdAt;

    public static InfoListResponseDto from(Info info) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M월 d일");
        String formattedDate = info.getCreatedAt().toLocalDate().format(formatter);

        return InfoListResponseDto.builder()
                .infoId(info.getId())
                .infoName(info.getInfoName())
                .infoContent(info.getInfoContent())
                .createdAt(formattedDate)
                .build();
    }
}
