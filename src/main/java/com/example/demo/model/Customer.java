package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model Customer cho demo Spring Security với JPA
 */
@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "customer_code", unique = true)
    private String code;
    
    @Column(name = "customer_name", nullable = false)
    private String name;
    
    @Column(name = "email")
    private String email;
    
    /**
     * Constructor với code và name
     */
    public Customer(String code, String name) {
        this.code = code;
        this.name = name;
    }
    
    /**
     * Constructor với code, name và email
     */
    public Customer(String code, String name, String email) {
        this.code = code;
        this.name = name;
        this.email = email;
    }
}