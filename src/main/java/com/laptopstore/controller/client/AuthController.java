package com.laptopstore.controller.client;

import com.laptopstore.entity.User;
import com.laptopstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@Controller
public class AuthController {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private UserService userService;
    
    // trang đăng nhập
    @GetMapping("/login")
    public String loginPage() {
        return "client/login"; 
    }

    //trang quên mật khẩu
    @GetMapping("/forgot-password")
public String forgotPasswordPage() {
    return "client/forgot-password"; 
}

// Có thể dùng @Value("${spring.mail.username}") để lấy đúng email gửi đi từ application.properties
@Value("${spring.mail.username}")
private String fromEmail;

//gửi đến mail
@PostMapping("/forgot-password")
public String processForgotPassword(@RequestParam("email") String email, Model model) {
    User user = userService.findByEmail(email); // hoặc userRepository.findByEmail(email).orElse(null)

    // 2. Nếu không tìm thấy email
    if (user == null) {
        model.addAttribute("error", "Không tìm thấy tài khoản nào gắn với email này!");
        return "client/forgot-password"; // sửa lại thành "forgot-password" nếu file nằm ngoài thư mục client
    }

    // 3. Tạo mật khẩu mới ngẫu nhiên (8 ký tự) & mã hóa lưu vào DB
    String newPassword = UUID.randomUUID().toString().substring(0, 8);
    user.setPassword(passwordEncoder.encode(newPassword));
    userService.save(user); // hoặc userRepository.save(user)

    // 4. Gửi email chứa mật khẩu mới
    try {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(email);
        message.setSubject("Cấp lại mật khẩu mới - Laptop Store");
        message.setText(
            "Xin chào,\n\n" +
            "Mật khẩu mới của bạn là: " + newPassword + "\n" +
            "Vui lòng đăng nhập và đổi lại mật khẩu để đảm bảo an toàn.\n\n" +
            "Trân trọng,\nLaptop Store"
        );
        mailSender.send(message);

        model.addAttribute("message", "Mật khẩu mới đã được gửi về email của bạn. Vui lòng kiểm tra hộp thư!");
    } catch (Exception e) {
      e.printStackTrace();
    model.addAttribute("error", "Không thể gửi email lúc này. Vui lòng thử lại sau!"); }

    return "client/forgot-password"; 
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