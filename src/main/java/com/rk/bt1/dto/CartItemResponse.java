package com.rk.bt1.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemResponse {

    private Long id;

    private String userId;

    private String productId;

    private Integer quantity;
}
