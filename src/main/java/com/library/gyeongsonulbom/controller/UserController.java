package com.library.gyeongsonulbom.controller;

import com.library.gyeongsonulbom.dto.Response;
import com.library.gyeongsonulbom.dto.notification.NotificationDetailListResponseDto;
import com.library.gyeongsonulbom.dto.notification.NotificationDetailResponseDto;
import com.library.gyeongsonulbom.dto.user.*;
import com.library.gyeongsonulbom.service.implement.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    @PostMapping("/attendance")
    public ResponseEntity<Response<Void>> checkAttendance(Principal principal, @RequestBody AttendanceRequestDto dto) {
        userService.checkAttendance(principal, dto);
        return Response.ok();
    }

    @PostMapping("/attendance-rfid")
    public ResponseEntity<Response<RfidResponseDto>> checkRfid(@RequestBody RfidRequestDto dto) {
        RfidResponseDto response = userService.checkRfid(dto);
        return Response.ok(response);
    }

    @PostMapping("/change-requests")
    public ResponseEntity<Response<Void>> changeRequest(Principal principal, @RequestBody ChangeRequestDto dto) {
        userService.changeRequest(principal, dto);
        return Response.ok();
    }

    @GetMapping("/activity")
    public ResponseEntity<Response<ActivityUserDateResponseDto>> activityCheck(Principal principal) {
        ActivityUserDateResponseDto activityUserDateResponseDto = userService.activityCheck(principal);
        return Response.ok(activityUserDateResponseDto);
    }

    @GetMapping("/name")
    public ResponseEntity<Response<UserNameResponseDto>> userNameResponse(Principal principal) {
        UserNameResponseDto userNameResponseDto = userService.userNameResponse(principal);
        return Response.ok(userNameResponseDto);
    }

    @GetMapping("/user-list")
    public ResponseEntity<Response<List<ChangeResponseFromUserList>>> changeResponseFromUserList(Principal principal, @ModelAttribute ChangeRequestFromUserList dto) {
        List<ChangeResponseFromUserList> response = userService.changeResponseFromUserList(principal, dto);
        return Response.ok(response);
    }

    @GetMapping("/notification-list")
    public ResponseEntity<Response<List<NotificationDetailListResponseDto>>> notificationDetailList(Principal principal) {
        List<NotificationDetailListResponseDto> notificationDetailList = userService.notificationDetailList(principal);
        return Response.ok(notificationDetailList);
    }

    @GetMapping("/notification/{notificationId}")
    public ResponseEntity<Response<NotificationDetailResponseDto>> notificationDetail(Principal principal, @PathVariable Long notificationId) {
        NotificationDetailResponseDto notificationDetailResponseDto = userService.notificationDetail(principal, notificationId);
        return Response.ok(notificationDetailResponseDto);
    }

}
