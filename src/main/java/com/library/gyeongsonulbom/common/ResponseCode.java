package com.library.gyeongsonulbom.common;

import lombok.Getter;

@Getter
public enum ResponseCode {
    // 200 OK
    OK("OK", "성공적으로 완료되었습니다."),

    // 400 Bad Request
    NOTLOGIN("NL", "로그인이 되어 있지 않습니다. 우선 로그인을 해주세요."),
    TE("TE", "토큰이 만료되었습니다."),
    IQ("IQ", "유효하지 않은 QR코드 세션 입니다."),
    NT("NT", "출석 시간이 아닙니다."),
    AI("AI", "이미 출석한 학생입니다."),
    ER("ER", "이미 등록된 카드입니다."),
    NR("NR", "등록되지 않은 카드입니다."),
    NA("NA", "오늘은 담당 요일이 아닙니다."),
    ND("ND", "해당 데이터는 존재하지 않습니다."),

    // 401 UNAUTHORIZED
    LOGINFAIL("LF", "아이디 또는 비밀번호가 올바르지 않습니다.");

    private final String code;
    private final String message;

    ResponseCode(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
