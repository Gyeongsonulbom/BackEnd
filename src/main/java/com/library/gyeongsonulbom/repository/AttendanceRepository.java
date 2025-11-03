package com.library.gyeongsonulbom.repository;

import com.library.gyeongsonulbom.entity.Attendance;
import com.library.gyeongsonulbom.entity.QrSession;
import com.library.gyeongsonulbom.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    boolean existsByUserIdAndSessionId(User user, QrSession session);
    boolean existsByUserIdAndAttendanceDate(User user, LocalDate today);
}
