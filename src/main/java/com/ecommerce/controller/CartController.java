package com.ecommerce.controller;

import com.ecommerce.dto.request.AddToCartRequest;
import com.ecommerce.dto.response.CartItemResponse;
import com.ecommerce.entity.User;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.CartService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepository;

    public CartController(
            CartService cartService,
            UserRepository userRepository
    ) {
        this.cartService = cartService;
        this.userRepository = userRepository;
    }

    // -----------------------------
    // Add product to cart
    // -----------------------------
    @PostMapping("/add")
    public void addToCart(
            @AuthenticationPrincipal String username,
            @RequestBody AddToCartRequest request
    ) {
        User user = userRepository
                .findByUsernameAndDeletedFalse(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        cartService.addProductToCart(
                user,
                request.getProductId(),
                request.getQuantity()
        );
    }

    // -----------------------------
    // Remove product from cart
    // -----------------------------
    @DeleteMapping("/remove/{productId}")
    public void removeFromCart(
            @AuthenticationPrincipal String username,
            @PathVariable Long productId
    ) {
        User user = userRepository
                .findByUsernameAndDeletedFalse(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        cartService.removeProductFromCart(user, productId);
    }

    // -----------------------------
    // Get cart (VIEW CART)
    // -----------------------------
    @GetMapping
    public List<CartItemResponse> getCart(
            @AuthenticationPrincipal String username
    ) {
        User user = userRepository
                .findByUsernameAndDeletedFalse(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        return cartService.getCartItems(user)
                .stream()
                .map(item -> {
                    CartItemResponse r = new CartItemResponse();
                    r.setProductId(item.getProduct().getId());
                    r.setProductName(item.getProduct().getName());
                    r.setPrice(item.getProduct().getPrice());
                    r.setQuantity(item.getQuantity());
                    return r;
                })
                .collect(Collectors.toList());
    }
}
