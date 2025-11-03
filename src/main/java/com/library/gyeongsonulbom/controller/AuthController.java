package com.library.gyeongsonulbom.controller;

import com.library.gyeongsonulbom.common.ResponseCode;
import com.library.gyeongsonulbom.dto.Response;
import com.library.gyeongsonulbom.dto.jwt.LoginUserRequestDto;
import com.library.gyeongsonulbom.dto.jwt.CreateAccessTokenResponse;
import com.library.gyeongsonulbom.service.implement.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Slf4j
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<Response<CreateAccessTokenResponse>> login(HttpServletResponse res, @RequestBody LoginUserRequestDto req) {
        CreateAccessTokenResponse token = authService.getAccessToken(res, req);
        if(token != null)
            return Response.ok(token);
        else
            return Response.fail(ResponseCode.LOGINFAIL, HttpStatus.UNAUTHORIZED);
    }

}
