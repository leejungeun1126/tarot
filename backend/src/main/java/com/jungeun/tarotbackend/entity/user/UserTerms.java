package com.jungeun.tarotbackend.entity.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jungeun.tarotbackend.entity.term.Terms;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "user_terms",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uq_user_terms",
            columnNames = {"user_id", "terms_id", "agreed_version"}
        )
    }
)
@Getter
@Setter
@ToString(exclude = {"user"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserTerms {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  // 회원
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  @JsonIgnore
  private User user;

  // 어떤 약관에 동의했는지
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "terms_id", nullable = false)
  @JsonIgnore
  private Terms terms;

  // 동의한 약관 버전
  @Column(name = "agreed_version", length = 10, nullable = false)
  private String agreedVersion;

  // 실제 동의 여부 (보통 true만 저장, 혹시 취소 이력 관리하고 싶으면 사용)
  @Column(name = "is_agreed", nullable = false)
  private boolean isAgreed;

  @CreationTimestamp
  @Column(name = "agreed_at", updatable = false, columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime agreedAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime updatedAt;
}