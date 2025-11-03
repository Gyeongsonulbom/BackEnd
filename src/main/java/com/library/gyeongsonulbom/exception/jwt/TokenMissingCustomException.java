package com.library.gyeongsonulbom.exception.jwt;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class TokenMissingCustomException extends RuntimeException {

    private final ResponseCode code;

    public TokenMissingCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}
