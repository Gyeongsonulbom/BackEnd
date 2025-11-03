package com.library.gyeongsonulbom.exception.attendance;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class NotOnTimeCustomException extends RuntimeException {

    private final ResponseCode code;

    public NotOnTimeCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}
