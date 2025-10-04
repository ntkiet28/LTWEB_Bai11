package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Main controller để test role-based authorization
 */
@Controller
public class MainController {

    @GetMapping("/")
    public String home(Authentication auth, Model model) {
        if (auth != null) {
            model.addAttribute("username", auth.getName());
            model.addAttribute("authorities", auth.getAuthorities());
        }
        return "dashboard";
    }

    @GetMapping("/new")
    public String newItem(Authentication auth, Model model) {
        model.addAttribute("action", "Tạo mới");
        model.addAttribute("message", "Chỉ ADMIN và CREATOR mới có quyền tạo mới");
        model.addAttribute("username", auth.getName());
        model.addAttribute("authorities", auth.getAuthorities());
        return "action-page";
    }

    @GetMapping("/edit/1")
    public String editItem(Authentication auth, Model model) {
        model.addAttribute("action", "Chỉnh sửa");
        model.addAttribute("message", "Chỉ ADMIN và EDITOR mới có quyền chỉnh sửa");
        model.addAttribute("username", auth.getName());
        model.addAttribute("authorities", auth.getAuthorities());
        return "action-page";
    }

    @GetMapping("/delete/1")
    public String deleteItem(Authentication auth, Model model) {
        model.addAttribute("action", "Xóa");
        model.addAttribute("message", "Chỉ ADMIN mới có quyền xóa");
        model.addAttribute("username", auth.getName());
        model.addAttribute("authorities", auth.getAuthorities());
        return "action-page";
    }
}