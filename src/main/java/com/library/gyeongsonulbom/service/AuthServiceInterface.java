package com.library.gyeongsonulbom.service;

import com.library.gyeongsonulbom.dto.jwt.LoginUserRequestDto;
import com.library.gyeongsonulbom.dto.jwt.CreateAccessTokenResponse;
import jakarta.servlet.http.HttpServletResponse;

public interface AuthServiceInterface {

    // 로그인(클라이언트에게 토큰 전송)
    CreateAccessTokenResponse getAccessToken(HttpServletResponse res, LoginUserRequestDto req);

    // 로그인 연장
    CreateAccessTokenResponse refreshAccessToken(String refreshToken, HttpServletResponse response);
}
