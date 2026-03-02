package com.example.placeorder;

import com.example.placeorder.dto.AddCartItemRequest;
import com.example.placeorder.dto.CartCreateRequest;
import com.example.placeorder.service.CartService;
import com.example.placeorder.service.ProductService;
import com.example.placeorder.dto.ProductCreateRequest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class PlaceOrderApiApplicationTests {

  @Autowired ProductService productService;
  @Autowired CartService cartService;

  @Test
  void addToCart_mergesQuantitiesForSameProduct() {
    var p = productService.create(new ProductCreateRequest("Test Product", "Book", new BigDecimal("100.00")));
    var cart = cartService.createCart(new CartCreateRequest("Tom", "Jakarta"));

    var c1 = cartService.addItem(cart.id(), new AddCartItemRequest(p.getId(), 1));
    assertThat(c1.items()).hasSize(1);
    assertThat(c1.items().get(0).qty()).isEqualTo(1);

    var c2 = cartService.addItem(cart.id(), new AddCartItemRequest(p.getId(), 2));
    assertThat(c2.items()).hasSize(1);
    assertThat(c2.items().get(0).qty()).isEqualTo(3);
    assertThat(c2.totalAmount()).isEqualByComparingTo("300.00");
  }
}
