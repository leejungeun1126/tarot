package com.jungeun.tarotbackend.entity.reading;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "reading_question")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ReadingQuestion {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  // reading_type FK ON DELETE CASCADE
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reading_category_id", nullable = false)
  private ReadingCategory readingCategory;

  // 질문 타입
  @Column(name = "question_type", length = 255, nullable = false)
  private String questionType;

  // 질문 내용
  @Column(name = "question_text", length = 255, nullable = false)
  private String questionText;

  // 노출 순서
  @Column(name = "sort_order", nullable = false)
  private Integer sortOrder;

  // 사용 여부
  @Column(name = "is_active", nullable = false)
  private Boolean isActive;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime updatedAt;
}