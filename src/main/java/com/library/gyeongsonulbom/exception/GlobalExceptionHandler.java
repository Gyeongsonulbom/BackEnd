package com.library.gyeongsonulbom.exception;

import com.library.gyeongsonulbom.common.ResponseCode;
import com.library.gyeongsonulbom.dto.Response;
import com.library.gyeongsonulbom.exception.attendance.AlreadyInAttendanceCustomException;
import com.library.gyeongsonulbom.exception.attendance.NotOnTimeCustomException;
import com.library.gyeongsonulbom.exception.attendance.TodayNotActivityCustomException;
import com.library.gyeongsonulbom.exception.info.DataMissingCustomException;
import com.library.gyeongsonulbom.exception.jwt.TokenMissingCustomException;
import com.library.gyeongsonulbom.exception.qr.InvalidQrCustomException;
import com.library.gyeongsonulbom.exception.rfid.RfidExistCustomException;
import com.library.gyeongsonulbom.exception.rfid.RfidNotExistCustomException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(TokenMissingCustomException.class)
    public ResponseEntity<Response<Void>> handleTokenMissingCustomException(TokenMissingCustomException e) {
        return Response.fail(ResponseCode.NOTLOGIN, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(InvalidQrCustomException.class)
    public ResponseEntity<Response<Void>> handleInvalidQrCustomException(InvalidQrCustomException e) {
        return Response.fail(ResponseCode.IQ, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotOnTimeCustomException.class)
    public ResponseEntity<Response<Void>> handleNotOnTimeCustomException(NotOnTimeCustomException e) {
        return Response.fail(ResponseCode.NT, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AlreadyInAttendanceCustomException.class)
    public ResponseEntity<Response<Void>> handleAlreadyInAttendanceCustomException(AlreadyInAttendanceCustomException e) {
        return Response.fail(ResponseCode.AI, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RfidExistCustomException.class)
    public ResponseEntity<Response<Void>> handleRfidExistCustomException(RfidExistCustomException e) {
        return Response.fail(ResponseCode.ER, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RfidNotExistCustomException.class)
    public ResponseEntity<Response<Void>> handleRfidNotExistCustomException(RfidNotExistCustomException e) {
        return Response.fail(ResponseCode.NR, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TodayNotActivityCustomException.class)
    public ResponseEntity<Response<Void>> handleTodayNotActivityCustomException(TodayNotActivityCustomException e) {
        return Response.fail(ResponseCode.NA, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataMissingCustomException.class)
    public ResponseEntity<Response<Void>> handleDataMissingCustomException(DataMissingCustomException e) {
        return Response.fail(ResponseCode.ND, HttpStatus.BAD_REQUEST);
    }
}
