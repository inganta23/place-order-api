package com.example.placeorder.dto;

import com.example.placeorder.entity.Product;
import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponse(
    Long id,
    String name,
    String type,
    BigDecimal price,
    Instant createdAt,
    Instant updatedAt
) {
  public static ProductResponse from(Product p) {
    return new ProductResponse(p.getId(), p.getName(), p.getType(), p.getPrice(), p.getCreatedAt(), p.getUpdatedAt());
  }
}
