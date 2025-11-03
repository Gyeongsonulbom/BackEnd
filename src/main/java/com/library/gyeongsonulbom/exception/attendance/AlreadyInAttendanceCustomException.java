package com.library.gyeongsonulbom.exception.attendance;

import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.Getter;

@Getter
public class AlreadyInAttendanceCustomException extends RuntimeException {

    private final ResponseCode code;

    public AlreadyInAttendanceCustomException(ResponseCode code) {
        super(code.getMessage());
        this.code = code;
    }

}
