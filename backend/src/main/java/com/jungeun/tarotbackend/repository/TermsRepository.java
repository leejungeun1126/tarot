package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.term.Terms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TermsRepository extends JpaRepository<Terms, Long> {
  Optional<Terms> findById(Long id);
  
  @Query("SELECT t FROM Terms t WHERE t.isActive = true order by t.sortOrder")
  List<Terms> findAllActive();
}
