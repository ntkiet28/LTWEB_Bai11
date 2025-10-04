package com.example.demo.repository;

import com.example.demo.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface cho UserInfo entity
 */
@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {
    
    /**
     * Tìm user theo name (username) - method chính cho authentication
     */
    Optional<UserInfo> findByName(String username);
    
    /**
     * Tìm user theo email
     */
    Optional<UserInfo> findByEmail(String email);
    
    /**
     * Kiểm tra user có tồn tại theo email không
     */
    boolean existsByEmail(String email);
    
    /**
     * Kiểm tra user có tồn tại theo name không
     */
    boolean existsByName(String name);
}