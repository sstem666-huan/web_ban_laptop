package com.laptopstore.controller.client;

import com.laptopstore.entity.Product;
import com.laptopstore.dto.CartItem;
import com.laptopstore.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private ProductService productService;

    // 1. Xem giỏ hàng
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        
        // duyệt toàn bộ sản phẩm xong tính tổng tiền
        double totalAmount = cart.stream().mapToDouble(CartItem::getTotalPrice).sum();
        
        model.addAttribute("cart", cart);
        model.addAttribute("totalAmount", totalAmount);
        return "client/cart";
    }

    // 2. Thêm sản phẩm vào giỏ hàng qua LINK (Dùng cho nút "Thêm giỏ hàng" ở trang chủ)
    @GetMapping("/add/{id}")
    public String addToCartGet(@PathVariable("id") Long productId, HttpSession session) {
        addProductToCart(productId, 1, session);
        return "redirect:/cart"; // Hoặc "redirect:/" nếu muốn bấm xong ở yên trang chủ
    }

    // 2.1. Thêm sản phẩm vào giỏ hàng qua FORM POST (Dùng nếu có form chọn số lượng)
    @PostMapping("/add")
    public String addToCartPost(@RequestParam("productId") Long productId,
                                @RequestParam(name = "quantity", defaultValue = "1") int quantity,
                                HttpSession session) {
        addProductToCart(productId, quantity, session);
        return "redirect:/cart";
    }

    // Hàm phụ trợ xử lý logic thêm chung để tránh lặp code
    private void addProductToCart(Long productId, int quantity, HttpSession session) {
        Product product = productService.getProductById(productId);
        if (product != null) {
            List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
            if (cart == null) {
                cart = new ArrayList<>();
                session.setAttribute("cart", cart);
            }

            // Kiểm tra xem sản phẩm đã có trong giỏ hàng chưa
            boolean found = false;
            for (CartItem item : cart) {
                if (item.getProduct().getId().equals(productId)) {
                    item.setQuantity(item.getQuantity() + quantity);
                    found = true;
                    break;
                }
            }

            // Nếu chưa có thì thêm mới vào giỏ
            if (!found) {
                cart.add(new CartItem(product, quantity));
            }
        }
    }

    // 3. Xóa sản phẩm khỏi giỏ hàng
    @GetMapping("/remove/{id}")
    public String removeItem(@PathVariable("id") Long productId, HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart != null) {
            cart.removeIf(item -> item.getProduct().getId().equals(productId));
        }
        return "redirect:/cart";
    }
}