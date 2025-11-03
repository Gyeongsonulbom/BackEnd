package com.library.gyeongsonulbom.repository;

import com.library.gyeongsonulbom.entity.Notification;
import com.library.gyeongsonulbom.entity.NotificationRead;
import com.library.gyeongsonulbom.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationReadRepository extends JpaRepository<NotificationRead, Long> {
    Optional<NotificationRead> findByUserIdAndNotificationId(User user, Notification notification);

    boolean existsByUserIdAndNotificationId(User user, Notification notification);
}
