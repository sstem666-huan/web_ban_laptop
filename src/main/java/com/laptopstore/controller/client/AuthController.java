package com.laptopstore.controller.client;

import com.laptopstore.entity.User;
import com.laptopstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // trang đăng nhập
    @GetMapping("/login")
    public String loginPage() {
        return "client/login"; 
    }

    // trang đăng ký
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "client/register";
    }

    // xử lý đăng ký tài khoản
    @PostMapping("/register")
    // tự động thu thập toàn bộ dữ liệu từ form HTML
    public String registerUser(@ModelAttribute("user") User user) {
        // Mặc định tài khoản đăng ký qua web là ROLE_USER
        userService.registerUser(user, "ROLE_USER");
        return "redirect:/login?success";
    }
}