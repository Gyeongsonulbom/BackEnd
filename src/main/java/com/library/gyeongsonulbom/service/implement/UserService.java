package com.library.gyeongsonulbom.service.implement;

import com.library.gyeongsonulbom.common.*;
import com.library.gyeongsonulbom.dto.notification.NotificationDetailListResponseDto;
import com.library.gyeongsonulbom.dto.notification.NotificationDetailResponseDto;
import com.library.gyeongsonulbom.dto.user.*;
import com.library.gyeongsonulbom.entity.*;
import com.library.gyeongsonulbom.exception.attendance.AlreadyInAttendanceCustomException;
import com.library.gyeongsonulbom.exception.attendance.NotOnTimeCustomException;
import com.library.gyeongsonulbom.exception.attendance.TodayNotActivityCustomException;
import com.library.gyeongsonulbom.exception.info.DataMissingCustomException;
import com.library.gyeongsonulbom.exception.jwt.TokenMissingCustomException;
import com.library.gyeongsonulbom.exception.qr.InvalidQrCustomException;
import com.library.gyeongsonulbom.exception.rfid.RfidNotExistCustomException;
import com.library.gyeongsonulbom.repository.*;
import com.library.gyeongsonulbom.service.UserServiceInterface;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService implements UserServiceInterface {

    private final QrSessionRepository qrSessionRepository;
    private final AttendanceRepository attendanceRepository;
    private final UserRepository userRepository;
    private final ChangeRequestsRepository changeRequestsRepository;
    private final RfidCardsRepository rfidCardsRepository;
    private final NotificationRepository notificationRepository;
    private final NotificationReadRepository notificationReadRepository;

    @Transactional
    @Override
    public void checkAttendance(Principal principal, AttendanceRequestDto dto) {

        User user = userRepository.findByUserIdAndDeletedAtIsNull(principal.getName())
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        QrSession session = qrSessionRepository.findBySessionUuid(dto.getUuid());
        if(session == null) throw new InvalidQrCustomException(ResponseCode.IQ);

        LocalDateTime now = LocalDateTime.now();

        LocalDate today = LocalDate.now();
        if (!isUserResponsibleForToday(user, today.getDayOfWeek())) {
            throw new TodayNotActivityCustomException(ResponseCode.NA);
        }

        // 중복 체크
        boolean exists = attendanceRepository.existsByUserIdAndSessionId(user, session);
        if(exists) throw new AlreadyInAttendanceCustomException(ResponseCode.AI);

        if(now.isBefore(session.getSessionStarted()) || now.isAfter(session.getSessionFinished())) {
            throw new NotOnTimeCustomException(ResponseCode.NT);
        }

        // 상태 결정
        AttendanceStatus status;
        if(now.isBefore(session.getSessionStarted().plusMinutes(10))) { // 13:00~13:10
            status = AttendanceStatus.Attendance;
        } else { // 13:10~13:30
            status = AttendanceStatus.Tardiness;
        }

        // 출석 기록 저장
        Attendance attendance = Attendance.builder()
                .userId(user)
                .sessionId(session)
                .attendanceDate(LocalDate.now())
                .attendanceCheckedAt(now)
                .attendanceStatus(status)
                .build();

        attendanceRepository.save(attendance);
    }

    @Scheduled(cron = "0 31 13 * * *", zone = "Asia/Seoul") // 매일 13:31
    public void markAbsentStudents() {
        log.info("markAbsentStudents 실행됨 - {}", LocalDateTime.now());
        LocalDate today = LocalDate.now();
        DayOfWeek todayDayOfWeek = today.getDayOfWeek();

        List<QrSession> todaySessions = qrSessionRepository.findAll().stream()
                .filter(s -> s.getSessionStarted().toLocalDate().equals(today))
                .toList();

        for (QrSession session : todaySessions) {
            List<User> allUsers = userRepository.findAll();

            for (User user : allUsers) {
                if (!isUserResponsibleForToday(user, todayDayOfWeek)) {
                    continue;
                }

                boolean exists = attendanceRepository.existsByUserIdAndSessionId(user, session);
                if (!exists) {
                    Attendance attendance = Attendance.builder()
                            .userId(user)
                            .sessionId(session)
                            .attendanceDate(today)
                            .attendanceCheckedAt(LocalDateTime.now())
                            .attendanceStatus(AttendanceStatus.Absence)
                            .build();
                    attendanceRepository.save(attendance);
                }
            }
        }
    }

    private boolean isUserResponsibleForToday(User user, DayOfWeek today) {
        Day userDay = user.getUserDay();
        if (userDay == null) return false;

        return switch (userDay) {
            case Mon -> today == DayOfWeek.MONDAY;
            case Tues -> today == DayOfWeek.TUESDAY;
            case Wed -> today == DayOfWeek.WEDNESDAY;
            case Thur -> today == DayOfWeek.THURSDAY;
            case Fri -> today == DayOfWeek.FRIDAY;
            default -> false;
        };
    }

    @Override
    public ActivityUserDateResponseDto activityCheck(Principal principal) {
        User user = userRepository.findByUserIdAndDeletedAtIsNull(principal.getName())
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        return switch (user.getUserDay()) {
            case Mon -> new ActivityUserDateResponseDto(1);
            case Tues -> new ActivityUserDateResponseDto(2);
            case Wed -> new ActivityUserDateResponseDto(3);
            case Thur -> new ActivityUserDateResponseDto(4);
            case Fri -> new ActivityUserDateResponseDto(5);
            case ALL -> new ActivityUserDateResponseDto(6);
        };

    }

    @Override
    public UserNameResponseDto userNameResponse(Principal principal) {
        User user = userRepository.findByUserIdAndDeletedAtIsNull(principal.getName())
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        return new UserNameResponseDto(user.getUserName());
    }

    @Transactional
    @Override
    public void changeRequest(Principal principal, ChangeRequestDto dto) {
        User toUser = userRepository.findByUserIdAndDeletedAtIsNull(principal.getName())
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        User fromUser = userRepository.findByIdAndDeletedAtIsNull(dto.getChangeUserId())
                .orElseThrow(() -> new IllegalArgumentException("사용자가 없음"));

        ChangeRequests changeRequest = ChangeRequests.builder()
                .toUserId(toUser)
                .fromUserId(fromUser)
                .changeRequestsDate(dto.getChangeDate())
                .changeRequestsReason(dto.getChangeReason())
                .changeRequestsStatus(ChangeRequestsStatus.Pending)
                .build();

        changeRequestsRepository.save(changeRequest);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ChangeResponseFromUserList> changeResponseFromUserList(Principal principal, ChangeRequestFromUserList dto) {
        User user = userRepository.findByUserIdAndDeletedAtIsNull(principal.getName())
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        LocalDate date = dto.getChangeRequestFromUserListDate();

        DayOfWeek dayOfWeek = date.getDayOfWeek();

        Day day = null;

        switch (dayOfWeek) {
            case MONDAY -> day = Day.Mon;
            case TUESDAY -> day = Day.Tues;
            case WEDNESDAY -> day = Day.Wed;
            case THURSDAY -> day = Day.Thur;
            case FRIDAY -> day = Day.Fri;
        }

        if (day == null) {
            throw new IllegalArgumentException("유효하지 않은 날짜입니다.");
        }

        List<User> fromUserList = userRepository.findByUserDayAndIdNot(day, user.getId());

        return fromUserList.stream()
                .map(ChangeResponseFromUserList::from)
                .filter(u -> !u.getUserId().equals(user.getId()))
                .filter(u -> u.getRole() != Role.ROLE_ADMIN)
                .toList();
    }

    @Transactional
    @Override
    public RfidResponseDto checkRfid(RfidRequestDto dto) {
        String uid = dto.getUid();

        RfidCards card = rfidCardsRepository.findByUID(uid)
                .orElseThrow(() -> new RfidNotExistCustomException(ResponseCode.NR));

        User user = card.getUserId();
        LocalDate today = LocalDate.now();

        // 오늘 담당 요일 확인
        if (!isUserResponsibleForToday(user, today.getDayOfWeek())) {
            throw new TodayNotActivityCustomException(ResponseCode.NA);
        }

        // 이미 출석했는지 확인
        boolean alreadyChecked = attendanceRepository.existsByUserIdAndAttendanceDate(user, today);
        if (alreadyChecked) {
            throw new AlreadyInAttendanceCustomException(ResponseCode.AI);
        }

        // 출석 등록
        Attendance attendance = Attendance.builder()
                .userId(user)
                .attendanceDate(today)
                .attendanceCheckedAt(LocalDateTime.now())
                .attendanceStatus(AttendanceStatus.Attendance)
                .build();

        attendanceRepository.save(attendance);

        return new RfidResponseDto(user.getUserName());
    }

    @Transactional
    @Override
    public List<NotificationDetailListResponseDto> notificationDetailList(Principal principal) {
        String username = principal.getName();

        User user = userRepository.findByUserIdAndDeletedAtIsNull(username)
                .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        List<Notification> notifications = notificationRepository.findAllByUserId(user);

        return notifications.stream().map(notification -> {
            boolean alreadyRead = notificationReadRepository
                    .existsByUserIdAndNotificationId(user, notification);

            return NotificationDetailListResponseDto.from(notification, alreadyRead ? 1 : 0);
            }).sorted((a, b) -> {
                        if (a.getIsRead() != b.getIsRead()) {
                            return a.getIsRead() - b.getIsRead();
                        }

                        return b.getCreatedAt().compareTo(a.getCreatedAt());
                    }).toList();
    }


    private void markAsRead(User user, Notification notification) {
        notificationReadRepository.findByUserIdAndNotificationId(user, notification)
                .ifPresentOrElse(
                        existing -> {
                            existing.setNotificationReadAt(LocalDateTime.now());
                            notificationReadRepository.save(existing);
                        },
                        () -> {
                            NotificationRead read = NotificationRead.builder()
                                    .userId(user)
                                    .notificationId(notification)
                                    .notificationReadAt(LocalDateTime.now())
                                    .build();
                            notificationReadRepository.save(read);
                        }
                );
    }

    @Transactional
    @Override
    public NotificationDetailResponseDto notificationDetail(Principal principal, Long notificationId) {
        String username = principal.getName();

        User user = userRepository.findByUserIdAndDeletedAtIsNull(username)
                        .orElseThrow(() -> new TokenMissingCustomException(ResponseCode.NOTLOGIN));

        Notification notification = notificationRepository.findById(notificationId)
                        .orElseThrow(() -> new DataMissingCustomException(ResponseCode.ND));

        markAsRead(user, notification);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M월 d일");
        String formattedDate = notification.getCreatedAt().toLocalDate().format(formatter);

        return NotificationDetailResponseDto.builder()
                .id(notificationId)
                .title(notification.getNotificationName())
                .content(notification.getNotificationContent())
                .formattedDate(formattedDate)
                .build();
    }


}
