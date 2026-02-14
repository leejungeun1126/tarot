package com.jungeun.tarotbackend.entity.reading;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jungeun.tarotbackend.entity.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "reading")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reading {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, updatable = false, length=36)
  private String uuid;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = true)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY, optional = true)
  @JoinColumn(name = "reading_category_id", nullable = true)
  private ReadingCategory readingCategory;

  @Column(name = "question", length = 255, nullable = false)
  private String question;

  @Column(name = "spread_type", length = 30, nullable = false)
  private String spreadType;

  @Column(name = "spread_count")
  private Integer spreadCount;

  @Column(name = "result_title", length = 255)
  private String resultTitle;

  @Column(name = "result_summary", columnDefinition = "TEXT")
  private String resultSummary;

  @Column(name = "overall_advice", columnDefinition = "TEXT")
  private String overallAdvice;

  // ✅ not null 유지하되, 기본값 자동 주입
  @Lob
  @Column(name = "result_detail", nullable = false, columnDefinition = "LONGTEXT")
  private String resultDetail;

  // ✅ not null 유지하되, 기본값 자동 주입
  @Column(name = "comment", nullable = false, length = 255)
  private String comment;

  @Column(name = "is_bookmarked", nullable = false)
  @ColumnDefault("0")
  private Boolean isBookmarked;

  @Column(name = "is_deleted", nullable = false)
  @ColumnDefault("0")
  private Boolean isDeleted;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false,
      columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime updatedAt;

  @JsonIgnore
  @OneToMany(mappedBy = "reading", cascade = CascadeType.ALL, orphanRemoval = true)
  @Builder.Default
  private List<ReadingPosition> readingPosition = new ArrayList<>();

  // ✅ 서비스에서 안 넣어도 DB not null 안 터지게 방어
  @PrePersist
  public void prePersist() {
    if (this.resultDetail == null) this.resultDetail = "{}";
    if (this.comment == null) this.comment = "";
    if (this.isBookmarked == null) this.isBookmarked = false;
    if (this.isDeleted == null) this.isDeleted = false;
  }
}
