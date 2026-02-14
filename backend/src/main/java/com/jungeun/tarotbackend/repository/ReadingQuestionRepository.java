package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.reading.ReadingCategory;
import com.jungeun.tarotbackend.entity.reading.ReadingQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReadingQuestionRepository extends JpaRepository<ReadingQuestion, Long> {
  List<ReadingQuestion> findAllByIsActiveTrueOrderByReadingCategoryIdAscSortOrderAsc();
  List<ReadingQuestion> findByReadingCategoryIdAndIsActiveTrueOrderBySortOrder(Long readingCategoryId);
}
