package com.example.placeorder.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record CheckoutResponse(
    Long orderId,
    BigDecimal totalAmount,
    Instant createdAt
) {}
