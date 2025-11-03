package com.library.gyeongsonulbom.service.implement;

import com.library.gyeongsonulbom.dto.jwt.RefreshToken;
import com.library.gyeongsonulbom.service.RefreshTokenServiceInterface;
import com.library.gyeongsonulbom.utils.cookie.CookieUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class RefreshTokenService implements RefreshTokenServiceInterface {

    private final RedisTemplate<String, Object> redisTemplate;
    private final CookieUtil cookieUtil;

    @Transactional
    @Override
    public void saveRefreshToken(String refreshToken, String userId) {
        RefreshToken token = RefreshToken.builder()
                .refreshToken(refreshToken)
                .userId(userId)
                .build();

        log.info("saveRefreshToken refreshToken={}", refreshToken);

        redisTemplate.opsForValue().set(
                userId,
                refreshToken,
                token.getTtl(),
                TimeUnit.SECONDS
        );
    }

    @Transactional
    @Override
    public void removeRefreshToken(String userId) {
        redisTemplate.delete(userId);
    }

    @Transactional(readOnly = true)
    @Override
    public void logout(Principal principal, HttpServletResponse res) {
        redisTemplate.delete(principal.getName());
        cookieUtil.removeCookie(res, "refresh-token");
    }

}

