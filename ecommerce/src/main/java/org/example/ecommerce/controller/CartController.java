package org.example.ecommerce.controller;

import lombok.RequiredArgsConstructor;
import org.example.ecommerce.model.Product;
import org.example.ecommerce.service.CartService;
import org.example.ecommerce.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final ProductService productService;

    @GetMapping
    public String view(Model model) {
        model.addAttribute("items", cartService.getItems());
        model.addAttribute("total", cartService.getTotal());
        return "client/cart";
    }

    @PostMapping("/add/{productId}")
    public String add(@PathVariable Long productId,
                      @RequestParam(defaultValue = "1") int quantity,
                      RedirectAttributes ra) {
        Product p = productService.findById(productId);
        cartService.add(p, quantity);
        ra.addFlashAttribute("success", "Đã thêm '" + p.getName() + "' vào giỏ hàng");
        return "redirect:/home";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long productId, @RequestParam int quantity) {
        cartService.update(productId, quantity);
        return "redirect:/cart";
    }

    @GetMapping("/remove/{productId}")
    public String remove(@PathVariable Long productId) {
        cartService.remove(productId);
        return "redirect:/cart";
    }
}
