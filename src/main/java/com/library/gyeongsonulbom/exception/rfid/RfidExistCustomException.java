package com.library.gyeongsonulbom.exception.rfid;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class RfidExistCustomException extends RuntimeException {

    private final ResponseCode code;

    public RfidExistCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}
