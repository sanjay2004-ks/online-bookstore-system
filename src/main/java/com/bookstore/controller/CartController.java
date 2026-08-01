package com.bookstore.controller;

import com.bookstore.entity.Cart;
import com.bookstore.entity.User;
import com.bookstore.service.CartService;
import com.bookstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userService.findUserByEmail(auth.getName());
    }

    @GetMapping
    public String viewCart(Model model) {
        User user = getAuthenticatedUser();
        Cart cart = cartService.getCartByUser(user);
        model.addAttribute("cart", cart);
        
        double total = cart.getCartItems().stream()
                .mapToDouble(item -> item.getBook().getPrice() * item.getQuantity())
                .sum();
        model.addAttribute("total", total);
        
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam("bookId") Long bookId, 
                            @RequestParam(value = "quantity", defaultValue = "1") int quantity) {
        User user = getAuthenticatedUser();
        cartService.addToCart(user, bookId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateQuantity(@RequestParam("cartItemId") Long cartItemId, 
                                 @RequestParam("quantity") int quantity) {
        User user = getAuthenticatedUser();
        cartService.updateQuantity(user, cartItemId, quantity);
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable("id") Long cartItemId) {
        User user = getAuthenticatedUser();
        cartService.removeFromCart(user, cartItemId);
        return "redirect:/cart";
    }
}
