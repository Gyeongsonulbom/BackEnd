package com.library.gyeongsonulbom.repository;

import com.library.gyeongsonulbom.dto.jwt.RefreshToken;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends CrudRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByUserId(String userId);
}
