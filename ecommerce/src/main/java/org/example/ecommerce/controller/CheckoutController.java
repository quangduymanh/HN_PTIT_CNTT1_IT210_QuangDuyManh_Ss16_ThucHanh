package org.example.ecommerce.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ecommerce.dto.CheckoutForm;
import org.example.ecommerce.exception.OutOfStockException;
import org.example.ecommerce.model.Order;
import org.example.ecommerce.service.CartService;
import org.example.ecommerce.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final CartService cartService;
    private final OrderService orderService;

    @GetMapping
    public String checkoutForm(Model model) {
        if (cartService.getItems().isEmpty()) return "redirect:/cart";
        model.addAttribute("checkoutForm", new CheckoutForm());
        model.addAttribute("items", cartService.getItems());
        model.addAttribute("total", cartService.getTotal());
        return "client/checkout";
    }

    @PostMapping
    public String placeOrder(@Valid @ModelAttribute("checkoutForm") CheckoutForm form,
                             BindingResult result,
                             Model model,
                             RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("items", cartService.getItems());
            model.addAttribute("total", cartService.getTotal());
            return "client/checkout";
        }

        try {
            Order order = orderService.placeOrder(form, cartService.getItems());
            cartService.clear();
            ra.addFlashAttribute("orderId", order.getId());
            return "redirect:/checkout/success";
        } catch (OutOfStockException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/cart";
        }
    }

    @GetMapping("/success")
    public String success() { return "client/order-success"; }
}
