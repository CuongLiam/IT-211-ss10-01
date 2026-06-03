package com.rk.bt1.service;

import com.rk.bt1.dto.AddCartItemRequest;
import com.rk.bt1.dto.CartItemResponse;

import java.util.List;

public interface CartItemService {

    CartItemResponse addToCart(
            AddCartItemRequest request
    );

    List<CartItemResponse> getCartByUserId(
            String userId
    );

    CartItemResponse getCartItemById(
            Long id
    );

    CartItemResponse updateCartItem(
            Long id,
            AddCartItemRequest request
    );

    void deleteCartItem(
            Long id
    );
}
