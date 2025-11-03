package com.library.gyeongsonulbom.repository;

import com.library.gyeongsonulbom.entity.QrSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QrSessionRepository extends JpaRepository<QrSession, Long> {
    QrSession findBySessionUuid(String sessionUuid);
}
