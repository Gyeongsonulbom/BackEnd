package com.library.gyeongsonulbom.exception.info;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class DataMissingCustomException extends RuntimeException {

    private final ResponseCode code;

    public DataMissingCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}