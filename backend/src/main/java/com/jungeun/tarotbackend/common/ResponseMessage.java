package com.jungeun.tarotbackend.common;

public interface ResponseMessage {
  // 200 Success
  String SUCCESS = "Success.";
  // 중복 아이디
  String DUPLICATE_ID = "Duplicate ID";
  // 중복 이메일
  String DUPLICATE_EMAIL = "Duplicate email";
  // 인증메일 전송 실패
  String MAIL_FAIL = "Mail send failed";
  // 로그인 실패
  String SIGN_IN_FAIL = "Sign-in failed";
  // 인증 실패
  String CERTIFICATE_FAIL = "Certification failed";
  // 인증 실패
  String CERTIFICATE_NOT_FOUND = "Certification not found";

  // 400 Bad Request - 요청 검증 실패 (DTO 필드 누락 등)
  String VALIDATION_FAIL = "Validation failed";

  // 401 Unauthorized - 인증 실패(비회원; 토큰 없음/잘못됨)
  String AUTH_FAIL = "Authentication failed";

  // 403 Forbidden - 인증은 됐지만 권한이 없는 경우
  String FORBIDDEN = "Access forbidden";

  //404
  String NOT_FOUND = "Not found.";

  // 500 Internal Server Error - DB 쿼리/트랜잭션 오류
  String DATABASE_ERROR = "Database error";

  // 500 Internal Server Error - OpenAI API 호출/응답 오류
  String AI_ERROR = "AI response error";

  // 500 Internal Server Error - JSON 직렬화/역직렬화 실패
  String SERIALIZE_FAIL = "Serialization failed";
}
