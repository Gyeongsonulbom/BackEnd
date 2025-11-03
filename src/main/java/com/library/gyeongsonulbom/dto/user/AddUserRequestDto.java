package com.library.gyeongsonulbom.dto.user;

import com.library.gyeongsonulbom.common.Day;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AddUserRequestDto {
    @Schema(defaultValue = "1")
    private Integer userGrade;

    @Schema(defaultValue = "1")
    private Integer userClass;

    @Schema(defaultValue = "1")
    private Integer userNum;

    @Schema(defaultValue = "홍길동")
    private String userName;

    @Schema(defaultValue = "월")
    private Day userDay;
}
