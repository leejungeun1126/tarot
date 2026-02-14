package com.jungeun.tarotbackend.entity.user;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Getter
@RequiredArgsConstructor
public class CustomOAuth2User implements OAuth2User {

  private final User user;                       // DB 유저
  private final Map<String, Object> attributes;  // OAuth2 attributes (kakao/naver)

  @Override
  public Map<String, Object> getAttributes() {
    return attributes;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    // Role enum이 USER/ADMIN 이런 값이면 그대로 사용 가능
    // 만약 "ROLE_USER" 형태를 원하면 여기에서 prefix 붙여줘
    return List.of(new SimpleGrantedAuthority(user.getRole().name()));
  }

  @Override
  public String getName() {
    // principal 이름으로 쓸 값 (보통 username/email)
    return user.getUsername();
  }

  // 편의 메서드: 기존처럼 username만 필요하면
  public String getUsername() {
    return user.getUsername();
  }
}
