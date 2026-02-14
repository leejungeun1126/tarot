package com.jungeun.tarotbackend.entity.term;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "terms",
    indexes = {
        @Index(name = "idx_terms_type", columnList = "terms_type")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Terms {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  // 약관 코드 (e.g. TERMS_SERVICE, TERMS_PRIVACY, TERMS_MARKETING)
  @Enumerated(EnumType.STRING)
  @Column(name = "terms_type", length = 50, nullable = false)
  private TermsType termsType;

  // 약관 제목
  @Column(name = "title", length = 100, nullable = false)
  private String title;

  // 약관 전문
  @Lob
  @Column(name = "content", nullable = true)
  private String content;

  // 필수 여부 (true = 필수, false = 선택)
  @Column(name = "is_required", nullable = false)
  private boolean isRequired;

  @Column(name = "is_active", nullable = false)
  private boolean isActive;

  @Column(name = "sort_order", nullable = false)
  private Integer sortOrder;

  // 약관 버전
  @Column(name = "version", length = 10, nullable = false)
  private String version;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdAt;
}