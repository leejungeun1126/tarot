package com.jungeun.tarotbackend.repository;

import com.jungeun.tarotbackend.entity.user.Role;
import com.jungeun.tarotbackend.entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface UserRepository extends JpaRepository<User, Long> {
  User findByUsername(String username);
  Boolean existsByUsername(String username);

//  @Modifying
//  @Query("update User set role = :role where username = :username")
//  void updateUserRole(@Param("username") String username, @Param("role") Role role);
}
