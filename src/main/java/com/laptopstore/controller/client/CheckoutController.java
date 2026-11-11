package com.laptopstore.controller.client;

import com.laptopstore.entity.Order;
import com.laptopstore.entity.OrderDetail;
import com.laptopstore.dto.CartItem;
import com.laptopstore.repository.OrderRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CheckoutController {

    @Autowired
    private OrderRepository orderRepository;

    // 1. Hiển thị trang thanh toán
    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart"; // Giỏ trống thì quay lại giỏ hàng
        }

        double totalAmount = cart.stream().mapToDouble(CartItem::getTotalPrice).sum();
        model.addAttribute("cart", cart);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("order", new Order());
        return "client/checkout";
    }

    // 2. Xử lý đặt hàng
    @PostMapping("/checkout")
    public String processCheckout(@ModelAttribute("order") Order order, HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/";
        }

        double totalAmount = cart.stream().mapToDouble(CartItem::getTotalPrice).sum();
        order.setTotalAmount(totalAmount);

        // Tạo danh sách chi tiết đơn hàng
        List<OrderDetail> orderDetails = new ArrayList<>();
        for (CartItem item : cart) {
            OrderDetail detail = new OrderDetail();
            detail.setProduct(item.getProduct());
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getProduct().getPrice());
            detail.setOrder(order);
            orderDetails.add(detail);
        }

        order.setOrderDetails(orderDetails);

        // Lưu đơn hàng vào Database
        orderRepository.save(order);

        // Xóa giỏ hàng sau khi đặt hàng thành công
        session.removeAttribute("cart");

        return "redirect:/order-success";
    }

    // 3. Trang đặt hàng thành công
    @GetMapping("/order-success")
    public String orderSuccess() {
        return "client/order-success";
    }
}