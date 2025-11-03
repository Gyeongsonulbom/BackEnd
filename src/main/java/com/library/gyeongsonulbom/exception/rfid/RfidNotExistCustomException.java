package com.library.gyeongsonulbom.exception.rfid;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class RfidNotExistCustomException extends RuntimeException {

    private final ResponseCode code;

    public RfidNotExistCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}
