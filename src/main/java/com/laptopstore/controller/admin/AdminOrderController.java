package com.laptopstore.controller.admin;

import com.laptopstore.entity.Order;
import com.laptopstore.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {

    @Autowired
    private OrderRepository orderRepository;

    // Xem danh sách đơn hàng
    @GetMapping("")
    public String listOrders(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        return "admin/order/list"; // Trỏ tới templates/admin/order/list.html
    }

    // Xem chi tiết đơn hàng
    @GetMapping("/detail/{id}")
    public String orderDetail(@PathVariable("id") Long id, Model model) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order == null) {
            return "redirect:/admin/orders";
        }
        model.addAttribute("order", order);
        return "admin/order/detail"; // Trỏ tới templates/admin/order/detail.html
    }

    // Cập nhật trạng thái đơn hàng (Ví dụ: Đang giao, Hoàn thành)
    @GetMapping("/status/{id}/{status}")
    public String updateStatus(@PathVariable("id") Long id, @PathVariable("status") String status) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order != null) {
            if (status.equals("shipping")) order.setStatus("Đang giao");
            else if (status.equals("completed")) order.setStatus("Hoàn thành");
            else if (status.equals("cancel")) order.setStatus("Đã hủy");
            orderRepository.save(order);
        }
        return "redirect:/admin/orders";
    }
}