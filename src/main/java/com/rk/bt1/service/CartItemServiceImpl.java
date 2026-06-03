package com.rk.bt1.service;

import com.rk.bt1.dto.AddCartItemRequest;
import com.rk.bt1.dto.CartItemResponse;
import com.rk.bt1.entity.CartItem;
import com.rk.bt1.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository cartItemRepository;

    @Override
    public CartItemResponse addToCart(
            AddCartItemRequest request
    ) {

        log.info(
                "Start add to cart: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        CartItem cartItem = cartItemRepository
                .findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                )
                .map(existingItem -> {
                    int newQuantity = existingItem.getQuantity() + request.getQuantity();

                    log.info(
                            "Product already exists in cart, increasing quantity: cartItemId={}, oldQuantity={}, addQuantity={}, newQuantity={}",
                            existingItem.getId(),
                            existingItem.getQuantity(),
                            request.getQuantity(),
                            newQuantity
                    );

                    existingItem.setQuantity(newQuantity);

                    return existingItem;
                })
                .orElseGet(() -> {
                    log.info(
                            "Product does not exist in cart, creating new cart item: userId={}, productId={}, quantity={}",
                            request.getUserId(),
                            request.getProductId(),
                            request.getQuantity()
                    );

                    return CartItem.builder()
                            .userId(request.getUserId())
                            .productId(request.getProductId())
                            .quantity(request.getQuantity())
                            .build();
                });

        CartItem savedItem = cartItemRepository.save(cartItem);

        log.info(
                "Add to cart completed: cartItemId={}, userId={}, productId={}, quantity={}",
                savedItem.getId(),
                savedItem.getUserId(),
                savedItem.getProductId(),
                savedItem.getQuantity()
        );

        return toResponse(savedItem);
    }

    @Override
    public List<CartItemResponse> getCartByUserId(
            String userId
    ) {

        log.info("Start get cart by userId: userId={}", userId);

        List<CartItemResponse> responses = cartItemRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();

        log.info(
                "Get cart completed: userId={}, totalItems={}",
                userId,
                responses.size()
        );

        return responses;
    }

    @Override
    public CartItemResponse getCartItemById(
            Long id
    ) {

        log.info("Start get cart item by id: id={}", id);

        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        log.info(
                "Get cart item completed: id={}, userId={}, productId={}, quantity={}",
                cartItem.getId(),
                cartItem.getUserId(),
                cartItem.getProductId(),
                cartItem.getQuantity()
        );

        return toResponse(cartItem);
    }

    @Override
    public CartItemResponse updateCartItem(
            Long id,
            AddCartItemRequest request
    ) {

        log.info(
                "Start update cart item: id={}, userId={}, productId={}, quantity={}",
                id,
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());

        CartItem savedItem = cartItemRepository.save(cartItem);

        log.info(
                "Update cart item completed: id={}, userId={}, productId={}, quantity={}",
                savedItem.getId(),
                savedItem.getUserId(),
                savedItem.getProductId(),
                savedItem.getQuantity()
        );

        return toResponse(savedItem);
    }

    @Override
    public void deleteCartItem(
            Long id
    ) {

        log.info("Start delete cart item: id={}", id);

        if (!cartItemRepository.existsById(id)) {
            throw new RuntimeException("Cart item not found");
        }

        cartItemRepository.deleteById(id);

        log.info("Delete cart item completed: id={}", id);
    }

    private CartItemResponse toResponse(
            CartItem cartItem
    ) {

        return CartItemResponse.builder()
                .id(cartItem.getId())
                .userId(cartItem.getUserId())
                .productId(cartItem.getProductId())
                .quantity(cartItem.getQuantity())
                .build();
    }
}
