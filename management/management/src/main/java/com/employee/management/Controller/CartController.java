package com.employee.management.Controller;

import com.employee.management.Service.CartService;
import com.employee.management.dto.CartItemRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("X-User-ID") String studentId,
            @RequestBody CartItemRequest request){
        if(!cartService.addToCart(studentId,request)){
            return ResponseEntity.badRequest().body("Product is Out of Stock or User Not Found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart(
            @RequestHeader("X-User-ID") String studentId,
            @PathVariable Long productId) {
        boolean deleted = cartService.deleteItemFromCart(studentId,productId);
        return deleted? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
