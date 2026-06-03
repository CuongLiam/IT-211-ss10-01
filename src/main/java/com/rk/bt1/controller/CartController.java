package com.rk.bt1.controller;

import com.rk.bt1.dto.AddCartItemRequest;
import com.rk.bt1.dto.CartItemResponse;
import com.rk.bt1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartItemService cartItemService;

    @PostMapping("/add")
    public CartItemResponse addToCart(
            @Valid @RequestBody AddCartItemRequest request
    ) {

        log.info(
                "Received add to cart request: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        CartItemResponse response = cartItemService.addToCart(request);

        log.info(
                "Add to cart request processed successfully: cartItemId={}, userId={}, productId={}, quantity={}",
                response.getId(),
                response.getUserId(),
                response.getProductId(),
                response.getQuantity()
        );

        return response;
    }

    @GetMapping("/{userId}")
    public List<CartItemResponse> getCartByUserId(
            @PathVariable String userId
    ) {

        log.info("Received get cart request: userId={}", userId);

        List<CartItemResponse> responses = cartItemService.getCartByUserId(userId);

        log.info(
                "Get cart request processed successfully: userId={}, totalItems={}",
                userId,
                responses.size()
        );

        return responses;
    }

    @GetMapping("/items/{id}")
    public CartItemResponse getCartItemById(
            @PathVariable Long id
    ) {

        log.info("Received get cart item request: id={}", id);

        return cartItemService.getCartItemById(id);
    }

    @PutMapping("/items/{id}")
    public CartItemResponse updateCartItem(
            @PathVariable Long id,
            @Valid @RequestBody AddCartItemRequest request
    ) {

        log.info(
                "Received update cart item request: id={}, userId={}, productId={}, quantity={}",
                id,
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        return cartItemService.updateCartItem(id, request);
    }

    @DeleteMapping("/items/{id}")
    public String deleteCartItem(
            @PathVariable Long id
    ) {

        log.info("Received delete cart item request: id={}", id);

        cartItemService.deleteCartItem(id);

        log.info("Delete cart item request processed successfully: id={}", id);

        return "Cart item deleted successfully";
    }
}
