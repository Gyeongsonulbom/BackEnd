package com.library.gyeongsonulbom.service;

import jakarta.servlet.http.HttpServletResponse;

import java.security.Principal;

public interface RefreshTokenServiceInterface {
    void saveRefreshToken(String refreshToken, String userId);
    void removeRefreshToken(String userId);
    void logout(Principal principal, HttpServletResponse res);
}
