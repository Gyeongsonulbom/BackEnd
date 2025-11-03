package com.library.gyeongsonulbom.repository;

import com.library.gyeongsonulbom.entity.Notification;
import com.library.gyeongsonulbom.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findAllByUserId(User userId);
}
