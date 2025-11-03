package com.library.gyeongsonulbom.dto.jwt;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;
import org.springframework.data.redis.core.index.Indexed;

import java.io.Serializable;

@Getter
@NoArgsConstructor
@RedisHash(value = "refreshToken")
public class RefreshToken implements Serializable {

    @Id
    @Indexed
    private String refreshToken;

    private String userId;

    @TimeToLive
    private Long ttl;

    @Builder
    public RefreshToken(String refreshToken, String userId) {
        this.refreshToken = refreshToken;
        this.userId = userId;
        this.ttl = 60 * 60 * 24 * 14L; // 2주
    }
}