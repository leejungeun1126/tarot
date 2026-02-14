package com.jungeun.tarotbackend.security.handler;

import com.jungeun.tarotbackend.entity.user.CustomOAuth2User;
import com.jungeun.tarotbackend.security.jwt.JwtProvider;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Log4j2
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
  private final JwtProvider jwtProvider;

  @Value("${app.jwt.expiration-in-ms}")
  private Long EXPIRATION_IN_MS;

  @Override
  public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                      Authentication authentication) throws IOException, ServletException {
    CustomOAuth2User oAuth2User = (CustomOAuth2User) authentication.getPrincipal();
    String username = oAuth2User.getName();
    String token = jwtProvider.create(username);

    response.sendRedirect(
        "http://localhost:5173/auth/oauth-response" +
            "#token=" + token +
            "&exp=" + EXPIRATION_IN_MS
    );
  }
}
