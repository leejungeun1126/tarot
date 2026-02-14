package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.email.EmailCertification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmailCertificationRepository extends JpaRepository<EmailCertification, Long> {
  Optional<EmailCertification> findTopByEmailOrderByCreatedAtDesc(String email);
}
