package com.library.gyeongsonulbom.dto.jwt;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginUserRequestDto {
    private String userId;
    private String userPassword;
}
