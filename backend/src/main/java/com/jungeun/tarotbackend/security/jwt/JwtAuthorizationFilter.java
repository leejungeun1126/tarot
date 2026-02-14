package com.jungeun.tarotbackend.security.jwt;

import com.jungeun.tarotbackend.entity.user.User;
import com.jungeun.tarotbackend.repository.UserRepository;
import com.jungeun.tarotbackend.security.UserPrincipal;
import com.jungeun.tarotbackend.security.utils.SecurityUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Component
@RequiredArgsConstructor
@Log4j2
public class JwtAuthorizationFilter extends OncePerRequestFilter {
  private final JwtProvider jwtProvider;
  private final UserRepository userRepository;

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    try {
      // 1) HTTP Request Header에 있는 Authorization 필드에서 Bearer 토큰 중 JWT만 가져옴
      String token = resolveToken(request);

      // 2) 토큰이 없으면 인증 없이 다음 필터로 진행
      if (token == null) {
        filterChain.doFilter(request, response);
        return;
      }

      // 3) 토큰이 있으면 검증 수행 → 정상일 경우 username(또는 userId) 반환
      String username = jwtProvider.validate(token);
      log.info(username);
      // 4) 유저 아이디 없으면 인증 처리 없이 다음 필터로 진행
      if (username == null) {
        filterChain.doFilter(request, response);
        return;
      }

      // 5) 토큰에서 얻은 username으로 DB에서 유저 정보 조회
      User user = userRepository.findByUsername(username);

      // 6) role → GrantedAuthority로 변환
      Set<GrantedAuthority> authorities = Set.of(SecurityUtils.convertToAuthority(user.getRole().name()));

      // 7) principal로 쓸 UserPrincipal 생성
      UserPrincipal principal = UserPrincipal.builder().username(user.getUsername()).password(user.getPassword())  // 사실 여기선 안 써도 되긴 함
          .user(user).authorities(authorities).build();

      // 8) Authentication 객체 생성 (principal에 UserPrincipal 사용)
      AbstractAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());

      // 10) 현재 요청의 상세 정보(IP, 세션 등) 인증 객체에 담기
      authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

      // 12) SecurityContextHolder에 현재 request의 SecurityContext 등록
      SecurityContextHolder.getContext().setAuthentication(authenticationToken);

    } catch (Exception e) {
      e.printStackTrace();
    }
    // filterChain을 받아와서 다음 필터로 넘겨줌
    filterChain.doFilter(request, response);
  }

  // request로부터 Bearer토큰을 꺼내오는 작업
  private String parseBearerToken(HttpServletRequest request) {
    // 1) HTTP Request Header에 있는 Authorization 필드를 가져 옴
    String authorization = request.getHeader("Authorization");
    log.info("Authorization header: " + authorization);

    // 2) Authorization 값이 비어 있으면 null 반환
    boolean hasAuthorizationHeader = StringUtils.hasText(authorization);
    log.info("hasAuthorizationHeader:" + hasAuthorizationHeader);
    if (!hasAuthorizationHeader) return null;

    // 3) Authorization 값이 "Bearer "로 시작하는지 확인 (Bearer 인증 방식)
    boolean isBearer = authorization.startsWith("Bearer ");
    if (!isBearer) return null;

    // 4) "Bearer " 접두어를 제외한 실제 JWT 토큰 문자열만 추출하여 반환
    String token = authorization.substring(7);
    return token;
  }

  // 쿠키에서 accessToken 추출하기
  private String parseTokenFromCookie(HttpServletRequest request) {
    if (request.getCookies() == null) return null;

    for (Cookie cookie : request.getCookies()) {
      if ("accessToken".equals(cookie.getName())) {
        return cookie.getValue();
      }
    }
    return null;
  }

  // Authorization 헤더 → 쿠키 순서로 토큰 탐색
  private String resolveToken(HttpServletRequest request) {
    // 1) Authorization 헤더에서 Bearer 토큰 가져오기
    String bearerToken = parseBearerToken(request);
    if (bearerToken != null) return bearerToken;

    // 2) Bearer 없으면 쿠키에서 accessToken 찾기
    return parseTokenFromCookie(request);
  }
}
