package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.user.UserTerms;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserTermsRepository extends JpaRepository<UserTerms,Long> {
}
