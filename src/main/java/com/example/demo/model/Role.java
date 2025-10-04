package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model Role để quản lý vai trò người dùng
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    
    private Long id;
    private String name;
    private String description;
    
    /**
     * Constructor với tên role
     */
    public Role(String name) {
        this.name = name;
    }
    
    /**
     * Constructor với tên và mô tả
     */
    public Role(String name, String description) {
        this.name = name;
        this.description = description;
    }
}