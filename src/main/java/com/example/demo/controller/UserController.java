package com.example.demo.controller;

import com.example.demo.entity.UserInfo;
import com.example.demo.service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Optional;

/**
 * Controller để xử lý các request liên quan đến UserInfo
 * Sử dụng UserInfoService thay vì trực tiếp repository
 */
@Controller
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserInfoService userInfoService;

    @GetMapping("/all")
    @ResponseBody
    public ResponseEntity<List<UserInfo>> getAllUsers() {
        List<UserInfo> users = userInfoService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{name}")
    @ResponseBody
    public ResponseEntity<UserInfo> getUserByName(@PathVariable("name") String name) {
        Optional<UserInfo> user = userInfoService.getUserByName(name);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/email/{email}")
    @ResponseBody
    public ResponseEntity<UserInfo> getUserByEmail(@PathVariable("email") String email) {
        Optional<UserInfo> user = userInfoService.getUserByEmail(email);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}