package com.jungeun.tarotbackend.repository;

public interface ReadingTopQuestionProjection {
  String getQuestion();
  Long getReadingCategoryId();

  String getCategory();
  String getTypeEn();
  String getTypeKr();

  Long getCnt();
}
