package com.example.placeorder.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record ProductCreateRequest(
    @NotBlank String name,
    @NotBlank String type,
    @NotNull @PositiveOrZero BigDecimal price
) {}
