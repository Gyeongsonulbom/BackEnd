package com.library.gyeongsonulbom.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class ChangeRequestDto {
    private LocalDate changeDate;
    private Long changeUserId;
    private String changeReason;
}
