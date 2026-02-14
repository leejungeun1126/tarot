package com.jungeun.tarotbackend.security;

import com.jungeun.tarotbackend.entity.user.Role;
import com.jungeun.tarotbackend.security.handler.OAuth2FailureHandler;
import com.jungeun.tarotbackend.security.handler.OAuth2SuccessHandler;
import com.jungeun.tarotbackend.security.jwt.JwtAuthorizationFilter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.HttpBasicConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Configurable // annotation bean을 bean으로 등록할 수 있도록 만들어줌
@Configuration  // 이 클래스를 bean으로 추가하겠다
@EnableWebSecurity  // 모든 요청 url이 스프링 시큐리티의 제어를 받도록 설정
@RequiredArgsConstructor
public class WebSecurityConfig {
  private final JwtAuthorizationFilter jwtAuthorizationFilter;
  private final DefaultOAuth2UserService oAuth2UserService;
  private final OAuth2SuccessHandler oAuth2SuccessHandler;

  @Bean
  public BCryptPasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  protected SecurityFilterChain configure(HttpSecurity http, OAuth2FailureHandler oAuth2FailureHandler) throws Exception {
    http
        .cors(cors -> cors
            .configurationSource(corsConfigurationSource()))
        .csrf(CsrfConfigurer::disable)
        .httpBasic(HttpBasicConfigurer::disable)
        .sessionManagement(sessionManagement -> sessionManagement
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )
        .authorizeHttpRequests(request -> request
            .requestMatchers("/", "/api/v1/auth/**", "/oauth2/**").permitAll()
            .requestMatchers("/api/v1/**").permitAll()
            .requestMatchers("/api/v1/user/**").hasRole(Role.USER.name())
            .requestMatchers("/api/v1/admin/**").hasRole(Role.ADMIN.name())
            .anyRequest().authenticated()
        )
        .oauth2Login(oauth2 -> oauth2
            .authorizationEndpoint(endpoint -> endpoint.baseUri("/api/v1/auth/oauth2"))
            .redirectionEndpoint(endpoint -> endpoint.baseUri("/oauth2/callback/*"))
            .userInfoEndpoint(endpoint -> endpoint.userService(oAuth2UserService))
            .successHandler(oAuth2SuccessHandler)
            .failureHandler(oAuth2FailureHandler)
        )
        .exceptionHandling(exceptionHandling -> exceptionHandling
            .authenticationEntryPoint(new FailedAuthenticationEntryPoint()))
        .addFilterBefore(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();
  }

  @Bean
  protected CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration cors = new CorsConfiguration();
//    cors.addAllowedOrigin("*");  // 모든 출처에 대해 허용
    cors.addAllowedHeader("*");  // 모든 헤더에 대해 허용
    cors.setAllowedOrigins(List.of("http://localhost:5173")); // 쿠키 허용하려면 프론트 주소 반드시 명시
    cors.setAllowCredentials(true); // 쿠키허용
    cors.setAllowedMethods(Arrays.asList(  "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", cors);// 모든 패턴에 대해 허용
    return source;
  }
}

class FailedAuthenticationEntryPoint implements AuthenticationEntryPoint {
  @Override
  public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
    response.setContentType("application/json");
    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
    response.getWriter().write("{\"code\":\"NP\",\"message\":\"No Permission.\"}");
  }
}

