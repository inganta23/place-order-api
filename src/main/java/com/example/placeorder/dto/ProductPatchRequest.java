package com.example.placeorder.dto;

import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record ProductPatchRequest(
        String name,
        String type,
        @PositiveOrZero BigDecimal price) {
}
