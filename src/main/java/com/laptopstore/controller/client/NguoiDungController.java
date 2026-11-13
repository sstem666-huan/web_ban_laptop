package com.laptopstore.controller.client;

import com.laptopstore.entity.User;
import com.laptopstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NguoiDungController {

    @Autowired
    private UserService userService;

    // hiển thị trang cá nhân
    @GetMapping("/profile")
    public String profilePage(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            User user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        return "client/nguoi-dung"; // Tên file html giao diện thông tin cá nhân
    }
}