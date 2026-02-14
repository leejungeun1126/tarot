package com.jungeun.tarotbackend.entity.reading;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jungeun.tarotbackend.entity.tarotcard.TarotCard;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
@Entity
@Table(name = "reading_position")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingPosition {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reading_id", nullable = false)
  private Reading reading;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tarot_card_id", nullable = false)
  private TarotCard tarotCard;

  @Column(name = "is_reversed", nullable = false)
  private Boolean isReversed;

  @Column(name = "position", nullable = false)
  private Integer position;

  @Column(name = "position_name", length = 50)
  private String positionName;

  // ✅ 오타 수정
  @Column(name = "position_result", columnDefinition = "TEXT")
  private String positionResult;

  // ✅ 오타 수정
  @Column(name = "position_advice", columnDefinition = "TEXT")
  private String positionAdvice;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false,
      columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime updatedAt;
}
