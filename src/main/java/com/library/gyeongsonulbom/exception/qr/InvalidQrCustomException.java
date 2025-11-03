package com.library.gyeongsonulbom.exception.qr;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class InvalidQrCustomException extends RuntimeException{

    private final ResponseCode code;

    public InvalidQrCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}
