package com.library.gyeongsonulbom.repository;

import com.library.gyeongsonulbom.common.Day;
import com.library.gyeongsonulbom.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserIdAndDeletedAtIsNull(String userId);

    Optional<User> findByIdAndDeletedAtIsNull(Long fromUserId);

    List<User> findByUserDayAndIdNot(Day day, Long userId);
}
