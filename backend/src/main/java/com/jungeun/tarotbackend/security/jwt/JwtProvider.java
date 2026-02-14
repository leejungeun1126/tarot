package com.jungeun.tarotbackend.security.jwt;

import com.jungeun.tarotbackend.security.UserPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;

public interface JwtProvider {
  String create(String username);
  String validate (String jwt);
}
