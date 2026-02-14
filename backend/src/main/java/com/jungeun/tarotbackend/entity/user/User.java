package com.jungeun.tarotbackend.entity.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jungeun.tarotbackend.entity.reading.Reading;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "users",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uq_provider_account",
            columnNames = {"provider", "provider_id"}
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  // 이메일 (Unique)
  @Column(name = "username", length = 50, nullable = false, unique = true)
  private String username;

  // BCrypt 암호화 패스워드 (소셜로그인 고려 null 허용)
  @JsonIgnore
  @Column(name = "password", length = 255)
  private String password;

  // 닉네임
  @Column(name = "name", length = 50, nullable = false)
  private String name;

  // google, kakao, naver...
  @Column(name = "provider", length = 20)
  private String provider;

  // 소셜 로그인에서 받은 고유 계정 ID
  @JsonIgnore
  @Column(name = "provider_id", length = 100)
  private String providerId;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime updatedAt;

  // USER / ADMIN
  @Enumerated(EnumType.STRING)
  @Column(name = "role", length = 20, nullable = false)
  private Role role;

  // 읽기 결과들 (유저 탈퇴 시 SET NULL 이라 mappedBy 쪽에서 cascade 안 줘도 됨)
  @JsonIgnore
  @OneToMany(mappedBy = "user")
  @Builder.Default
  private List<Reading> readings = new ArrayList<>();
}