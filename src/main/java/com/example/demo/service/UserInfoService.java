package com.example.demo.service;

import com.example.demo.entity.UserInfo;
import com.example.demo.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class để implement UserDetailsService cho Spring Security
 * Sử dụng UserInfo entity từ database
 */
@Service
public class UserInfoService implements UserDetailsService {

    @Autowired
    private UserInfoRepository repository;

    public UserInfoService(UserInfoRepository userInfoRepository) {
        this.repository = userInfoRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserInfo> userInfo = repository.findByName(username);
        return userInfo.map(UserInfoUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("user not found: " + username));
    }

    /**
     * Thêm method để lưu user mới
     */
    public String addUser(UserInfo userInfo) {
        // Có thể thêm validation và password encoding ở đây
        repository.save(userInfo);
        return "User added successfully";
    }

    /**
     * Lấy user theo name
     */
    public Optional<UserInfo> getUserByName(String name) {
        return repository.findByName(name);
    }

    /**
     * Lấy user theo email
     */
    public Optional<UserInfo> getUserByEmail(String email) {
        return repository.findByEmail(email);
    }

    /**
     * Lấy tất cả users
     */
    public List<UserInfo> getAllUsers() {
        return repository.findAll();
    }
}