package com.example.placeorder.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateCartItemQtyRequest(
    @NotNull @Min(1) Integer quantity
) {}
