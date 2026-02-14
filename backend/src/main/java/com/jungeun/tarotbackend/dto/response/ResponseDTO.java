package com.jungeun.tarotbackend.dto.response;

import com.jungeun.tarotbackend.common.ResponseCode;
import com.jungeun.tarotbackend.common.ResponseMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Getter
@AllArgsConstructor
public class ResponseDTO<T> {
  private String code;
  private String message;
  private T data;

  public ResponseDTO() {
    this.code = ResponseCode.SUCCESS;
    this.message = ResponseMessage.SUCCESS;
    this.data = null;
  }

  // 성공 + data 포함해서 반환
  public static <T> ResponseEntity<ResponseDTO<T>> success(T data) {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.SUCCESS,
        ResponseMessage.SUCCESS,
        data
    );
    return ResponseEntity.status(HttpStatus.OK).body(body);
  }

  // 200 - 아이디 중복
  public static <T> ResponseEntity<ResponseDTO<T>> duplicateId() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.DUPLICATE_ID,
        ResponseMessage.DUPLICATE_ID,
        null
    );
    return ResponseEntity.status(HttpStatus.OK).body(body);
  }

  // 200 - 이메일 중복
  public static <T> ResponseEntity<ResponseDTO<T>> duplicateEmail() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.DUPLICATE_EMAIL,
        ResponseMessage.DUPLICATE_EMAIL,
        null
    );
    return ResponseEntity.status(HttpStatus.OK).body(body);
  }

  // 200 - 이메일 발송 실패
  public static <T> ResponseEntity<ResponseDTO<T>> mailFail() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.MAIL_FAIL,
        ResponseMessage.MAIL_FAIL,
        null
    );
    return ResponseEntity.status(HttpStatus.OK).body(body);
  }

  // 200 - 로그인 실패
  public static <T> ResponseEntity<ResponseDTO<T>> signInFail() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.SIGN_IN_FAIL,
        ResponseMessage.SIGN_IN_FAIL,
        null
    );
    return ResponseEntity.status(HttpStatus.OK).body(body);
  }

  // 200 - 인증 코드 불일치
  public static <T> ResponseEntity<ResponseDTO<T>> certificateFail() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.CERTIFICATE_FAIL,
        ResponseMessage.CERTIFICATE_FAIL,
        null
    );
    return ResponseEntity.status(HttpStatus.OK).body(body);
  }

  // 200 - 인증 코드 불일치
  public static <T> ResponseEntity<ResponseDTO<T>> certificateNotFound() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.CERTIFICATE_NOT_FOUND,
        ResponseMessage.CERTIFICATE_NOT_FOUND,
        null
    );
    return ResponseEntity.status(HttpStatus.OK).body(body);
  }




  // 400 - 요청 검증 실패
  public static <T> ResponseEntity<ResponseDTO<T>> validationFail() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.VALIDATION_FAIL,
        ResponseMessage.VALIDATION_FAIL,
        null
    );
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
  }

  // 401 - 인증 실패 (로그인 안 됨)
  public static <T> ResponseEntity<ResponseDTO<T>> authFail() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.AUTH_FAIL,
        ResponseMessage.AUTH_FAIL,
        null
    );
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
  }

  // 403 - 인가 실패 (권한 없음)
  public static <T> ResponseEntity<ResponseDTO<T>> forbidden() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.FORBIDDEN,
        ResponseMessage.FORBIDDEN,
        null
    );
    return ResponseEntity.status(HttpStatus.FORBIDDEN).body(body);
  }
  // 404 - not found
  public static <T> ResponseEntity<ResponseDTO<T>> notFound() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.NOT_FOUND,
        ResponseMessage.NOT_FOUND,
        null
    );
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
  }

  // 500 - DB 에러 (추상적)
  public static <T> ResponseEntity<ResponseDTO<T>> databaseError() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.DATABASE_ERROR,
        ResponseMessage.DATABASE_ERROR,
        null
    );
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
  }
  // 500 - OpenAI 오류
  public static <T> ResponseEntity<ResponseDTO<T>> aiError() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.AI_ERROR,
        ResponseMessage.AI_ERROR,
        null
    );
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
  }

  // 500 - JSON 직렬화 실패
  public static <T> ResponseEntity<ResponseDTO<T>> serializeFail() {
    ResponseDTO<T> body = new ResponseDTO<>(
        ResponseCode.SERIALIZE_FAIL,
        ResponseMessage.SERIALIZE_FAIL,
        null
    );
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
  }

}
