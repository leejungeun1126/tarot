package com.jungeun.tarotbackend.entity.tarotcard;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jungeun.tarotbackend.entity.reading.ReadingPosition;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tarot_card")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TarotCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 카드 영문 (Unique)
    @Column(name = "name_en", length = 50, nullable = false, unique = true)
    private String nameEn;

    // 카드 한글
    @Column(name = "name_kr", length = 50, nullable = false)
    private String nameKr;

    // MAJOR / MINOR
    @Column(name = "arcana_type", length = 20, nullable = false)
    private String arcanaType;

    // 0~21 또는 1~10
    @Column(name = "card_number")
    private Integer cardNumber;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // 키워드
    @Column(name = "keyword", length = 255)
    private String keyword;

    // 역방향 키워드
    @Column(name = "reverse_keyword", length = 255)
    private String reverseKeyword;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    // 이 카드가 사용된 리딩 카드들
    @JsonIgnore
    @OneToMany(mappedBy = "tarotCard")
    @Builder.Default
    private List<ReadingPosition> readingCards = new ArrayList<>();
}