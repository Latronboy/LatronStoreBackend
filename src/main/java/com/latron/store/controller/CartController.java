package com.latron.store.controller;

import com.latron.store.model.CartItem;
import com.latron.store.payload.request.CartAddRequest;
import com.latron.store.security.UserDetailsImpl;
import com.latron.store.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    private Long getUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userDetails.getId();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCartItems() {
        return ResponseEntity.ok(cartService.getCartItems(getUserId()));
    }

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody CartAddRequest cartAddRequest) {
        CartItem cartItem = cartService.addToCart(getUserId(), cartAddRequest.getProductId(), cartAddRequest.getQuantity());
        return ResponseEntity.ok(cartItem);
    }

    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long productId) {
        cartService.removeFromCart(getUserId(), productId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/update")
    public ResponseEntity<CartItem> updateCartItem(@Valid @RequestBody CartAddRequest cartAddRequest) {
        CartItem cartItem = cartService.updateCartItem(getUserId(), cartAddRequest.getProductId(), cartAddRequest.getQuantity());
        return ResponseEntity.ok(cartItem);
    }
}
