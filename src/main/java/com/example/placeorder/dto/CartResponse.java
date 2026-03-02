package com.example.placeorder.dto;

import com.example.placeorder.entity.Cart;
import com.example.placeorder.entity.CartItem;
import com.example.placeorder.entity.CartStatus;
import java.math.BigDecimal;
import java.util.List;

public record CartResponse(
    Long id,
    String customerName,
    String address,
    CartStatus status,
    List<CartItemResponse> items,
    BigDecimal totalAmount
) {
  public static CartResponse from(Cart cart) {
    List<CartItemResponse> items = cart.getItems().stream().map(ci -> toItem(ci)).toList();
    BigDecimal total = items.stream()
        .map(CartItemResponse::lineTotal)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    return new CartResponse(cart.getId(), cart.getCustomerName(), cart.getAddress(), cart.getStatus(), items, total);
  }

  private static CartItemResponse toItem(CartItem ci) {
    var p = ci.getProduct();
    BigDecimal unit = ci.getUnitPriceSnapshot();
    BigDecimal line = unit.multiply(BigDecimal.valueOf(ci.getQty()));
    return new CartItemResponse(ci.getId(), p.getId(), p.getName(), p.getType(), unit, ci.getQty(), line);
  }
}
