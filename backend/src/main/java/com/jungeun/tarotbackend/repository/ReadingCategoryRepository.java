package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import com.jungeun.tarotbackend.entity.reading.ReadingType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReadingCategoryRepository extends JpaRepository<ReadingCategory, Long> {
  @Query("SELECT r FROM ReadingCategory r WHERE r.isActive = true order by r.id, r.typeEn, r.sortOrder")
  List<ReadingCategory> findAllActive();

  @Query("SELECT r FROM ReadingCategory r WHERE r.typeEn = :typeEn AND r.isActive = true ORDER BY r.sortOrder")
  List<ReadingCategory> findActiveByTypeEn(@Param("typeEn") ReadingType typeEn);

  @Query("""
    select distinct c
    from ReadingCategory c
    left join fetch c.questions q
    where c.isActive = true
      and c.typeEn = :typeEn
      and (q.isActive = true or q is null)
    order by c.id asc, q.sortOrder asc
    """)
  List<ReadingCategory> findAllActiveWithQuestionsByTypeEn(@Param("typeEn") ReadingType typeEn);
}
