package com.library.gyeongsonulbom.exception.attendance;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class TodayNotActivityCustomException extends RuntimeException {

    private final ResponseCode code;

    public TodayNotActivityCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}
