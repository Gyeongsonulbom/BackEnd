package com.library.gyeongsonulbom.controller;

import com.library.gyeongsonulbom.dto.Response;
import com.library.gyeongsonulbom.dto.info.infoCreateRequestDto;
import com.library.gyeongsonulbom.dto.notification.NotificationMessageRequestDto;
import com.library.gyeongsonulbom.dto.user.AcceptChangeRequestDto;
import com.library.gyeongsonulbom.dto.user.AddUserRequestDto;
import com.library.gyeongsonulbom.dto.user.RfidRegisterRequestDto;
import com.library.gyeongsonulbom.repository.QrSessionRepository;
import com.library.gyeongsonulbom.service.implement.AdminService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
@Slf4j
public class AdminController {

    private final AdminService adminService;
    private final QrSessionRepository qrSessionRepository;

    @PostMapping("/users")
    public ResponseEntity<Response<Void>> signup(AddUserRequestDto dto) {
        adminService.signup(dto);
        return Response.ok();
    }

    @PostMapping("/qr")
    public ResponseEntity<Response<Void>> createQrNow() {
        adminService.generateDailyQrSession();
        return Response.ok();
    }

    @PostMapping("/info")
    public ResponseEntity<Response<Void>> createInfo(Principal principal, @RequestPart("infoCreateRequest") infoCreateRequestDto dto, @RequestPart(value = "files", required = false) MultipartFile[] files) {
        adminService.createInfo(principal, dto, files);
        return Response.ok();
    }

    @PutMapping("/change-requests")
    public ResponseEntity<Response<Void>> acceptChangeRequest(@RequestBody AcceptChangeRequestDto dto) {
        adminService.acceptChangeRequest(dto);
        return Response.ok();
    }

    @GetMapping("/qr/today")
    public ResponseEntity<Resource> getTodayQr() {
        try {
            Resource qrResource = adminService.getTodayQrResource();
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_PNG)
                    .body(qrResource);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/card-register")
    public ResponseEntity<Response<Void>> registerCard(@RequestBody RfidRegisterRequestDto dto) {
        adminService.registerCard(dto);
        return Response.ok();
    }

    @PostMapping("/send")
    public ResponseEntity<Response<Void>> sendNotification(@RequestBody NotificationMessageRequestDto dto) {
        adminService.createNotification(dto);
        return Response.ok();
    }

}
