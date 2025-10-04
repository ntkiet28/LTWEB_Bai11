package com.example.demo.repository;

import com.example.demo.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface cho Customer entity
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    /**
     * Tìm customer theo code
     */
    Optional<Customer> findByCode(String code);
    
    /**
     * Kiểm tra customer có tồn tại theo code không
     */
    boolean existsByCode(String code);
    
    /**
     * Tìm customer theo email
     */
    Optional<Customer> findByEmail(String email);
}