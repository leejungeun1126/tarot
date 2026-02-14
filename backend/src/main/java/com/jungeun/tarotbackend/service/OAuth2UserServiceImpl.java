package com.jungeun.tarotbackend.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jungeun.tarotbackend.entity.user.CustomOAuth2User;
import com.jungeun.tarotbackend.entity.user.Role;
import com.jungeun.tarotbackend.entity.user.User;
import com.jungeun.tarotbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Log4j2
public class OAuth2UserServiceImpl extends DefaultOAuth2UserService {
  private final UserRepository userRepository;

  @Override
  public OAuth2User loadUser(OAuth2UserRequest request) throws OAuth2AuthenticationException {

    OAuth2User oAuth2User = super.loadUser(request);

    String currentProvider = request.getClientRegistration().getRegistrationId(); // ✅ 중요
    Map<String, Object> attributes = oAuth2User.getAttributes();

    String email;
    String nickname;
    String providerId;

    if ("kakao".equalsIgnoreCase(currentProvider)) {
      Map<String, Object> kakaoAccount = (Map<String, Object>) attributes.get("kakao_account");
      email = (String) kakaoAccount.get("email");

      Map<String, Object> profile = (Map<String, Object>) kakaoAccount.get("profile");
      nickname = (String) profile.get("nickname");

      providerId = String.valueOf(attributes.get("id"));

    } else if ("naver".equalsIgnoreCase(currentProvider)) {
      Map<String, Object> response = (Map<String, Object>) attributes.get("response");

      providerId = String.valueOf(response.get("id"));
      email = (String) response.get("email");
      nickname = (String) response.get("nickname");

    } else {
      throw new OAuth2AuthenticationException(
          // 지원하지 않는 OAuth Provider
          new OAuth2Error("unsupported_provider", null, null)
      );
    }

    if (email == null || email.isBlank()) {
      throw new OAuth2AuthenticationException(
          // 이메일 미제공
          new OAuth2Error("email_required", null, null)
      );
    }

    User user = userRepository.findByUsername(email);

    if (user != null) {
      if (user.getProvider() == null || user.getProvider().isBlank()) {
        throw new OAuth2AuthenticationException(
            // 이미 가입된 이메일
            new OAuth2Error("already_local_user", null, null)
        );
      }
      if (!user.getProvider().equalsIgnoreCase(currentProvider)) {
        throw new OAuth2AuthenticationException(
            // 다른 sns 가입
            new OAuth2Error("provider_mismatch", null, null)
        );
      }
      return new CustomOAuth2User(user, attributes);
    }

    User newUser = User.builder()
        .username(email)
        .password("OAUTH2_USER")
        .name(nickname)
        .role(Role.USER)
        .provider(currentProvider)
        .providerId(providerId)
        .build();

    userRepository.save(newUser);

    return new CustomOAuth2User(newUser, attributes);
  }
};