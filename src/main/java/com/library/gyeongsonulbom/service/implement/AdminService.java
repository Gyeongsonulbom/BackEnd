package com.library.gyeongsonulbom.service.implement;

import com.library.gyeongsonulbom.common.ChangeRequestsStatus;
import com.library.gyeongsonulbom.common.Day;
import com.library.gyeongsonulbom.common.ResponseCode;
import com.library.gyeongsonulbom.common.Role;
import com.library.gyeongsonulbom.dto.info.infoCreateRequestDto;
import com.library.gyeongsonulbom.dto.notification.NotificationMessageRequestDto;
import com.library.gyeongsonulbom.dto.notification.NotificationRequestDto;
import com.library.gyeongsonulbom.dto.user.*;
import com.library.gyeongsonulbom.entity.*;
import com.library.gyeongsonulbom.exception.info.DataMissingCustomException;
import com.library.gyeongsonulbom.exception.jwt.TokenMissingCustomException;
import com.library.gyeongsonulbom.exception.rfid.RfidExistCustomException;
import com.library.gyeongsonulbom.repository.*;
import com.library.gyeongsonulbom.service.AdminServiceInterface;
import com.library.gyeongsonulbom.utils.qr.QrCodeGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.security.Principal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Slf4j
public class AdminService implements AdminServiceInterface {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserRepository userRepository;
    private final QrSessionRepository qrSessionRepository;
    private final ChangeRequestsRepository changeRequestsRepository;
    private final RfidCardsRepository rfidCardsRepository;
    private final InfoRepository infoRepository;
    private final InfoImageRepository infoImageRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final NotificationRepository notificationRepository;

    @Override
    @Transactional
    public void signup(AddUserRequestDto dto) {
        int grade = dto.getUserGrade();
        int classNum = dto.getUserClass();
        int studentNum = dto.getUserNum();

        String formattedNum = String.format("%02d", studentNum);

        // 아이디 자동 생성
        String userId = "gbsw" + grade + classNum + formattedNum;

        log.info("생성된 아이디: {}", userId);

        User user = User.builder()
                .userId(userId)
                .userPassword(bCryptPasswordEncoder.encode("1234"))
                .userName(dto.getUserName())
                .userGrade(dto.getUserGrade())
                .userClass(dto.getUserClass())
                .userNum(dto.getUserNum())
                .userDay(dto.getUserDay())
                .role(Role.ROLE_USER)
                .build();

        userRepository.save(user);
    }

    @Override
    public void generateDailyQrSession() {
        try {
            LocalDate today = LocalDate.now();
            String uuid = UUID.randomUUID().toString();
            String qrFolderPath = "upload/qrImages/";

            QrSession session = QrSession.builder()
                    .sessionUuid(uuid)
                    .sessionStarted(today.atTime(13, 0))   // 출석 시작
                    .sessionFinished(today.atTime(13, 30)) // 출석 종료
                    .build();

            qrSessionRepository.save(session);

            BufferedImage qrImage = QrCodeGenerator.generateQRCodeImage(uuid, 300, 300);

            String fileName = today + ".png"; // 예: 2025-10-27.png
            File outputFile = new File(qrFolderPath + fileName);

            // 폴더가 없으면 생성
            File folder = new File(qrFolderPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            ImageIO.write(qrImage, "PNG", outputFile);
            log.info("QR 이미지 저장 완료: {}", outputFile.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Resource getTodayQrResource() throws Exception {
        LocalDate today = LocalDate.now();
        String qrFolderPath = "upload/qrImages/";
        String fileName = today + ".png"; // 예: 2025-10-27.png
        File file = new File(qrFolderPath + fileName);

        if (!file.exists()) {
            throw new Exception("오늘 QR 파일이 존재하지 않습니다.");
        }

        return new FileSystemResource(file);
    }

    @Transactional
    @Override
    public void acceptChangeRequest(AcceptChangeRequestDto dto) {
        ChangeRequests changeRequest = changeRequestsRepository.findById(dto.getChangeRequestId())
                .orElseThrow(() -> new RuntimeException("해당 변경 요청이 없습니다."));

        User toUser = changeRequest.getToUserId();
        User fromUser = changeRequest.getFromUserId();

        Day tempDay = toUser.getUserDay();
        toUser.setUserDay(fromUser.getUserDay());
        fromUser.setUserDay(tempDay);

        userRepository.save(toUser);
        userRepository.save(fromUser);

        changeRequest.setChangeRequestsStatus(ChangeRequestsStatus.Accept);
        changeRequestsRepository.save(changeRequest);
    }

    @Transactional
    @Override
    public void registerCard(RfidRegisterRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 학생입니다."));

        if (rfidCardsRepository.existsByUID(dto.getUid())) {
            throw new RfidExistCustomException(ResponseCode.ER);
        }

        RfidCards card = RfidCards.builder()
                .userId(user)
                .UID(dto.getUid())
                .build();

        rfidCardsRepository.save(card);
    }

    @Transactional
    @Override
    public void createInfo(Principal principal, infoCreateRequestDto dto, MultipartFile[] files) {
        User user = userRepository.findByUserIdAndDeletedAtIsNull(principal.getName())
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        Info info = Info.builder()
                .userId(user)
                .infoName(dto.getInfoName())
                .infoContent(dto.getInfoContent())
                .infoViews(0)
                .build();

        infoRepository.save(info);

        if (files != null && files.length > 0) {
            saveImages(info, files);
        }
    }

    private void saveImages(Info info, MultipartFile[] files) {
        if (files == null || files.length == 0) return;

        try {
            // 1. 현재 실행 위치 기준 절대 경로
            File uploadDir = new File("upload/info");
            if (!uploadDir.exists() && !uploadDir.mkdirs()) {
                throw new RuntimeException("업로드 폴더 생성 실패: " + uploadDir.getAbsolutePath());
            }

            for (MultipartFile file : files) {
                if (file == null || file.isEmpty()) continue;

                String originalName = file.getOriginalFilename();
                String extension = "";

                if (originalName != null && originalName.contains(".")) {
                    extension = originalName.substring(originalName.lastIndexOf("."));
                }

                String fileName = UUID.randomUUID() + extension;
                File dest = new File(uploadDir.getAbsolutePath(), fileName);

                // 파일 저장
                file.transferTo(dest);

                // DB 저장
                InfoImage infoImage = InfoImage.builder()
                        .info(info)
                        .imageUrl("/uploads/info/" + fileName)
                        .build();

                infoImageRepository.save(infoImage);
            }

        } catch (IOException e) {
            throw new RuntimeException("이미지 업로드 실패", e);
        }
    }


    // 특정 사용자에게 알림 보내기
    private void sendNotification(Long userId, String title, String content, String createdAt) {
        NotificationRequestDto message = new NotificationRequestDto(userId, title, content, createdAt);

        messagingTemplate.convertAndSend("/api/topic/user-" + userId, message);
    }

    // 알림 DB 저장 및 알림 전송
    public void createNotification(NotificationMessageRequestDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new DataMissingCustomException(ResponseCode.ND));

        Notification notification = Notification.builder()
                .userId(user)
                .notificationName(dto.getTitle())
                .notificationContent(dto.getContent())
                .build();

        notificationRepository.save(notification);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M월 d일");
        String formattedDate = notification.getCreatedAt().toLocalDate().format(formatter);


        // 웹소켓 실시간 전송
        sendNotification(user.getId(), dto.getTitle(), dto.getContent(), formattedDate);
    }


}
