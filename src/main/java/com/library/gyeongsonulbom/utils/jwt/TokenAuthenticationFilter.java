package com.library.gyeongsonulbom.utils.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.gyeongsonulbom.common.ResponseCode;
import com.library.gyeongsonulbom.dto.Response;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class TokenAuthenticationFilter extends OncePerRequestFilter {
    private final TokenProvider tokenProvider;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String HEADER = "Authorization";
        String authorizationHeader = request.getHeader(HEADER);
        String token = getAccessToken(authorizationHeader);
        try {
            // 있으면 토큰 저장
            if (token != null) {
                Authentication authentication = tokenProvider.getAuthentication(token);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
            // 다음 필터로 이동
            filterChain.doFilter(request, response);
        } catch (IllegalArgumentException e) {
            log.error("Invalid JWT Token", e);
            throw new JwtException("Invalid Token. 유효하지 않은 토큰");
        } catch (ExpiredJwtException e) {
            log.error("Expired JWT Token", e);
            sendErrorResponse(response, ResponseCode.TE, HttpStatus.UNAUTHORIZED);
        } catch (SignatureException e) {
            log.error("Signature Error", e);
            throw new JwtException("Signature Failed. 인증 실패");
        }

    }
    private void sendErrorResponse(HttpServletResponse response, ResponseCode code, HttpStatus status) throws IOException {
        response.setStatus(status.value());
        response.setContentType("application/json;charset=UTF-8");

        // Response.fail를 JSON 문자열로 변환
        String json = new ObjectMapper().writeValueAsString(Response.fail(code, status));
        response.getWriter().write(json);
    }

    private String getAccessToken(String authorizationHeader) {
        String PREFIX = "Bearer ";
        if (authorizationHeader != null && authorizationHeader.startsWith(PREFIX))
            return authorizationHeader.substring(PREFIX.length());
        else
            return null;
    }
}
