package com.library.gyeongsonulbom.service;

import com.library.gyeongsonulbom.dto.info.infoCreateRequestDto;
import com.library.gyeongsonulbom.dto.notification.NotificationMessageRequestDto;
import com.library.gyeongsonulbom.dto.user.AcceptChangeRequestDto;
import com.library.gyeongsonulbom.dto.user.AddUserRequestDto;
import com.library.gyeongsonulbom.dto.user.RfidRegisterRequestDto;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;

public interface AdminServiceInterface {

    // 학생 등록
    void signup(AddUserRequestDto dto);

    // 당일 QR코드 생성
    void generateDailyQrSession();

    // 당일 QR코드 불러오기
    Resource getTodayQrResource() throws Exception;

    // 날짜 변경 수락
    void acceptChangeRequest(AcceptChangeRequestDto dto);

    // RFID 카드 등록
    void registerCard(RfidRegisterRequestDto dto);

    // 도움말 작성
    void createInfo(Principal principal, infoCreateRequestDto dto, MultipartFile[] files);

    // 알림 작성
    void createNotification(NotificationMessageRequestDto dto);
}
