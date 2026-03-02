package com.example.placeorder.dto;

import java.math.BigDecimal;

public record CartItemResponse(
    Long id,
    Long productId,
    String productName,
    String productType,
    BigDecimal unitPrice,
    Integer qty,
    BigDecimal lineTotal
) {}
