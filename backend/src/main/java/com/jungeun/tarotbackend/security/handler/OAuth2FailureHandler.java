package com.jungeun.tarotbackend.security.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public class OAuth2FailureHandler extends SimpleUrlAuthenticationFailureHandler {

  @Override
  public void onAuthenticationFailure(
      HttpServletRequest request,
      HttpServletResponse response,
      AuthenticationException exception
  ) throws IOException {

    String errorCode = "oauth_error";
    String message = "소셜 로그인에 실패했어요.";

    if (exception instanceof OAuth2AuthenticationException oauthEx) {
      OAuth2Error error = oauthEx.getError();
      if (error != null) {
        errorCode = error.getErrorCode();
      }
    }

    String redirectUrl =
        "http://localhost:5173/auth/oauth-error"
            + "?code=" + URLEncoder.encode(errorCode, StandardCharsets.UTF_8);
    response.sendRedirect(redirectUrl);
  }
}
