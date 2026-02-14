package com.jungeun.tarotbackend.security.utils;

import com.jungeun.tarotbackend.entity.user.User;
import com.jungeun.tarotbackend.repository.UserRepository;
import com.jungeun.tarotbackend.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@Log4j2
@RequiredArgsConstructor
public class SecurityUtils {
  private final UserRepository userRepository;
  // principal에서 바로 User 꺼냄
  public User getCurrentUser() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    if (auth == null || !auth.isAuthenticated()) {
      return null;
    }

    Object principal = auth.getPrincipal();

    if (principal instanceof UserPrincipal userPrincipal) {
      return userPrincipal.getUser();
    }

    // 혹시 다른 타입이면 로그만 남기고 null
    log.warn("Unexpected principal type: {}", principal.getClass());
    return null;
  }

  // role → ROLE_X 형태로 바꿔주는 유틸 (CustomUserDetailsService, JwtFilter 모두에서 사용 가능)
  public static final String ROLE_PREFIX = "ROLE_";

  public static SimpleGrantedAuthority convertToAuthority(String role) {
    String formatRole = role.startsWith(ROLE_PREFIX) ? role : ROLE_PREFIX + role;
    return new SimpleGrantedAuthority(formatRole);
  }
}
