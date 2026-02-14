package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.reading.Reading;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReadingRepository extends JpaRepository<Reading,Long> {
  Optional<Reading> findByUuid(String uuid);

  // 특정 날짜(00:00~24:00) 목록
  List<Reading> findByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(
      Long userId, LocalDateTime start, LocalDateTime end
  );

  // 기간 내 날짜 목록 distinct
  @Query(value = """
      SELECT DISTINCT DATE(r.created_at) AS d
      FROM reading r
      WHERE r.user_id = :userId
        AND r.created_at >= :from
        AND r.created_at < :toPlusOneDay
      ORDER BY d
      """, nativeQuery = true)
  List<java.sql.Date> findDistinctReadingDates(
      @Param("userId") Long userId,
      @Param("from") LocalDateTime from,
      @Param("toPlusOneDay") LocalDateTime toPlusOneDay
  );

  @Query("""
    select
      r.question as question,
      rc.id as readingCategoryId,
      rc.category as category,
      rc.typeKr as typeKr,
      cast(rc.typeEn as string) as typeEn,
      count(r.id) as cnt
    from Reading r
      join r.readingCategory rc
    where
      r.createdAt >= :from
      and r.isDeleted = false
      and rc.isActive = true
    group by
      r.question, rc.id, rc.category, rc.typeKr, rc.typeEn
    order by
      count(r.id) desc
  """)
  List<ReadingTopQuestionProjection> findTopQuestionsLastMonth(
      @Param("from") LocalDateTime from,
      Pageable pageable
  );

  Page<Reading> findByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(
      Long userId, LocalDateTime start, LocalDateTime end, Pageable pageable
  );

}
