package com.library.gyeongsonulbom.service.implement;

import com.library.gyeongsonulbom.common.ResponseCode;
import com.library.gyeongsonulbom.config.JwtProperties;
import com.library.gyeongsonulbom.dto.jwt.LoginUserRequestDto;
import com.library.gyeongsonulbom.dto.jwt.CreateAccessTokenResponse;
import com.library.gyeongsonulbom.dto.jwt.RefreshToken;
import com.library.gyeongsonulbom.entity.User;
import com.library.gyeongsonulbom.exception.jwt.TokenMissingCustomException;
import com.library.gyeongsonulbom.repository.RefreshTokenRepository;
import com.library.gyeongsonulbom.repository.UserRepository;
import com.library.gyeongsonulbom.service.AuthServiceInterface;
import com.library.gyeongsonulbom.utils.cookie.CookieUtil;
import com.library.gyeongsonulbom.utils.jwt.TokenProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;

@RequiredArgsConstructor
@Service
public class AuthService implements AuthServiceInterface {

    private final TokenProvider tokenProvider;
    private final PasswordEncoder passwordEncoder;
    private final JwtProperties jwtProperties;
    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenService refreshTokenService;
    private final CookieUtil cookieUtil;
    private final UserRepository userRepository;

    @Override
    public CreateAccessTokenResponse getAccessToken(HttpServletResponse res, LoginUserRequestDto req) {
        User user = userRepository.findByUserIdAndDeletedAtIsNull(req.getUserId())
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));
        if(user != null) {
            if(passwordEncoder.matches(req.getUserPassword(), user.getUserPassword())) {
                return createAccessToken(res, user, null);
            }
        }
        return null;
    }

    private CreateAccessTokenResponse createAccessToken(HttpServletResponse res, User user, String refreshToken) {
        Duration tokenDuration = Duration.ofMinutes(jwtProperties.getDuration());
        Duration refreshDuration = Duration.ofMinutes(jwtProperties.getRefreshDuration());

        RefreshToken savedRefreshToken = refreshTokenRepository.findByUserId(user.getUserId()).orElse(null);

        if(savedRefreshToken != null && refreshToken != null) {
            if(!savedRefreshToken.getRefreshToken().equals(refreshToken))
                return new CreateAccessTokenResponse(null, null);
        }

        String accessToken = tokenProvider.generateToken(user, tokenDuration, true);
        String newRefreshToken = tokenProvider.generateToken(user, refreshDuration, false);

        refreshTokenService.removeRefreshToken(user.getUserId());
        refreshTokenService.saveRefreshToken(newRefreshToken, user.getUserId());

        int ttl = 60 * 60 * 24 * 14;

        cookieUtil.removeCookie(res, "refresh-token");
        cookieUtil.addCookie(res, "refresh-token", newRefreshToken, ttl);

        return new CreateAccessTokenResponse(user.getId(), accessToken);
    }

    @Override
    public CreateAccessTokenResponse refreshAccessToken(String refreshToken, HttpServletResponse response) {
        try {
            if (refreshToken == null) {
                throw new RuntimeException("Refresh token not found");
            }

            Claims claims = tokenProvider.getClaims(refreshToken);
            String type = claims.get("type", String.class);

            if (!"R".equals(type)) {
                throw new RuntimeException("Invalid token type");
            }

            User user = userRepository.findByUserIdAndDeletedAtIsNull(claims.getSubject())
                    .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

            return createAccessToken(response, user, refreshToken);

        } catch (ExpiredJwtException e) {
            return new CreateAccessTokenResponse(null, null);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
