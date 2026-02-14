package com.jungeun.tarotbackend.entity.reading;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reading_category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "questions")
public class ReadingCategory {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Enumerated(EnumType.STRING)
  @Column(name = "type_en", length = 50, nullable = false)
  private ReadingType typeEn;

  // 연애/금전/직업커리어/학업진로/일상건강/대인관계
  @Column(name = "type_kr", length = 50, nullable = false)
  private String typeKr;

  // 연애/애정운/썸/짝사랑/이별/재회/결혼/금전/투자
  @Column(name = "category", length = 30, nullable = false)
  private String category;

  // 운세 타입 설명
  @Column(name = "description", length = 255, nullable = false)
  private String description;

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

  // 이 타입에 속한 질문 리스트
  @JsonIgnore
  @OneToMany(mappedBy = "readingCategory", cascade = CascadeType.ALL, orphanRemoval = true)
  @Builder.Default
  private List<ReadingQuestion> questions = new ArrayList<>();
}