package com.bookstore.service;

import com.bookstore.entity.Cart;
import com.bookstore.entity.User;

public interface CartService {
    Cart getCartByUser(User user);
    void addToCart(User user, Long bookId, int quantity);
    void updateQuantity(User user, Long cartItemId, int quantity);
    void removeFromCart(User user, Long cartItemId);
    void clearCart(User user);
}
