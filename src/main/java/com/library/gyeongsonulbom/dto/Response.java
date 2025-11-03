package com.library.gyeongsonulbom.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.library.gyeongsonulbom.common.ResponseCode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Getter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)  // 필드가 Null일때, 미노출 처리 한다.
public class Response<T> {

    private String code;
    private String message;
    private T data;

    public Response(ResponseCode code, T data) {
        this.code = code.getCode();
        this.message = code.getMessage();
        this.data = data;
    }

    public static ResponseEntity<Response<Void>> ok() {
        return ResponseEntity.ok(new Response<>(ResponseCode.OK, null));
    }

    public static <T> ResponseEntity<Response<T>> ok(T data) {
        return ResponseEntity.ok(new Response<>(ResponseCode.OK, data));
    }

    public static <T> ResponseEntity<Response<T>> customOk(ResponseCode code) {
        return ResponseEntity.ok(new Response<>(code, null));
    }

    public static <T> ResponseEntity<Response<T>> fail(ResponseCode code, HttpStatus status) {
        return ResponseEntity.status(status).body(new Response<>(code, null));
    }



}
