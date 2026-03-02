package com.example.placeorder.dto;

import jakarta.validation.constraints.NotBlank;

public record CartCreateRequest(
    @NotBlank String customerName,
    @NotBlank String address
) {}
