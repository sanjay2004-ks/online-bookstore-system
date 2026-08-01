package com.bookstore.controller;

import com.bookstore.entity.Cart;
import com.bookstore.entity.Order;
import com.bookstore.entity.User;
import com.bookstore.service.CartService;
import com.bookstore.service.OrderService;
import com.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userService.findUserByEmail(auth.getName());
    }

    @GetMapping("/checkout")
    public String checkout(Model model) {
        User user = getAuthenticatedUser();
        Cart cart = cartService.getCartByUser(user);
        
        if (cart.getCartItems().isEmpty()) {
            return "redirect:/cart";
        }
        
        model.addAttribute("cart", cart);
        model.addAttribute("user", user);
        
        double total = cart.getCartItems().stream()
                .mapToDouble(item -> item.getBook().getPrice() * item.getQuantity())
                .sum();
        model.addAttribute("total", total);
        
        return "checkout";
    }

    @PostMapping("/place")
    public String placeOrder(@RequestParam("shippingAddress") String shippingAddress,
                             @RequestParam("paymentMethod") String paymentMethod,
                             RedirectAttributes redirectAttributes) {
        User user = getAuthenticatedUser();
        try {
            Order order = orderService.placeOrder(user, shippingAddress, paymentMethod);
            redirectAttributes.addFlashAttribute("successMessage", "Order placed successfully! Order ID: " + order.getId());
            return "redirect:/order/history";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/order/checkout";
        }
    }

    @GetMapping("/history")
    public String orderHistory(Model model) {
        User user = getAuthenticatedUser();
        List<Order> orders = orderService.getOrdersByUser(user);
        model.addAttribute("orders", orders);
        return "order_history";
    }
}
