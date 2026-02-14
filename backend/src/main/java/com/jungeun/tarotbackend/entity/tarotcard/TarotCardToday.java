package com.jungeun.tarotbackend.entity.tarotcard;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tarot_today")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TarotCardToday {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tarotcard_id", nullable = false)
  private TarotCard tarotCard;

  // 역방향
  @Column(name = "reverse", length = 50, nullable = false)
  private boolean reverse;

  // 요약 타이틀
  @Column(name = "title", length = 255)
  private String title;

  // 짧은 요약
  @Column(name = "summary", columnDefinition = "TEXT")
  private String summary;

  // 카드 핵심 해석
  @Column(name = "interpretation", columnDefinition = "TEXT")
  private String interpretation;

  // 키워드
  @Column(name = "overall_advice", columnDefinition = "TEXT")
  private String overallAdvice;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime updatedAt;
}
