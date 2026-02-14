package com.jungeun.tarotbackend.common;

public interface ResponseCode {
  // 200
  String SUCCESS = "SU";

  String DUPLICATE_ID = "DI";     // 중복 아이디
  String DUPLICATE_EMAIL = "DE";  // 중복 이메일
  String MAIL_FAIL = "MF";        // 인증메일 전송 실패

  String SIGN_IN_FAIL = "SF";     // 로그인 실패
  String CERTIFICATE_FAIL = "CF"; // 인증 실패
  String CERTIFICATE_NOT_FOUND = "CNF";

  // 400
  String VALIDATION_FAIL = "VF";  // 요청 검증 실패 (DTO 필드 누락 등)
  // 401
  String AUTH_FAIL = "AF";        // 인증 실패(비회원; 토큰 없음/잘못됨)
  // 403
  String FORBIDDEN = "FB";        // 인가 실패(권한 없음)
  //404
  String NOT_FOUND = "NF";

  // 500
  String DATABASE_ERROR = "DBE";  // 데이터베이내 에러
  String AI_ERROR = "AE";         // open ai 에러
  String SERIALIZE_FAIL = "SE";   // json 변환 실패
}
