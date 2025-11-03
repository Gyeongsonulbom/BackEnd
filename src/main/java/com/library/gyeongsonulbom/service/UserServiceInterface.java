package com.library.gyeongsonulbom.service;

import com.library.gyeongsonulbom.dto.notification.NotificationDetailListResponseDto;
import com.library.gyeongsonulbom.dto.notification.NotificationDetailResponseDto;
import com.library.gyeongsonulbom.dto.user.*;

import java.security.Principal;
import java.util.List;

public interface UserServiceInterface {
    // QR을 통한 출석체크
    void checkAttendance(Principal principal, AttendanceRequestDto dto);

    // (13:31) 결석 처리
    void markAbsentStudents();

    // 담당 요일 확인
    ActivityUserDateResponseDto activityCheck(Principal principal);

    // 로그인 한 사용자 이름 불러오기
    UserNameResponseDto userNameResponse(Principal principal);

    // 요일 변경 요청
    void changeRequest(Principal principal, ChangeRequestDto dto);

    // 날짜 별 담당 학생
    List<ChangeResponseFromUserList> changeResponseFromUserList(Principal principal, ChangeRequestFromUserList dto);

    // RFID 카드를 통한 출석체크
    RfidResponseDto checkRfid(RfidRequestDto dto);

    // 학생 별 알림 리스트
    List<NotificationDetailListResponseDto> notificationDetailList(Principal principal);

    // 학생 별 알림 상세
    NotificationDetailResponseDto notificationDetail(Principal principal, Long notificationId);
}
