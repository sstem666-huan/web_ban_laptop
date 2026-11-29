package com.laptopstore.controller.client;
import com.laptopstore.entity.Category;
import com.laptopstore.entity.Product;
import com.laptopstore.service.CategoryService;
import com.laptopstore.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

   @GetMapping("/")
    public String homePage(Model model, 
                           @RequestParam(name = "keyword", required = false) String keyword,
                           @RequestParam(name = "categoryId", required = false) Long categoryId) {
        List<Product> products;

        // tìm kiếm theo từ khóa
        if (keyword != null && !keyword.isEmpty()) {
            products = productService.searchProducts(keyword);
            model.addAttribute("keyword", keyword);
        }
        // tìm kiếm theo danh mục
        else if (categoryId != null) {
            products = productService.getProductsByCategoryId(categoryId); // Bạn định nghĩa hàm này ở ProductService
            model.addAttribute("selectedCategoryId", categoryId);
        } 
        // lấy tất cả sản phẩm
        else {
            products = productService.getAllProducts();
        }

        List<Category> categories = categoryService.getAllCategories();
        
        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        return "client/index";
    }

    // chi tiết sản phẩm
    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable("id") Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/"; // Nếu không tìm thấy sản phẩm thì quay về trang chủ
        }
        model.addAttribute("product", product);
        return "client/product-detail"; // Trỏ đến file HTML chi tiết sản phẩm
    }
}
