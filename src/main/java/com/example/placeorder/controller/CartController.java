package com.example.placeorder.controller;

import com.example.placeorder.dto.*;
import com.example.placeorder.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/v1/carts")
@Tag(name = "Cart")
public class CartController {

  private final CartService service;

  public CartController(CartService service) {
    this.service = service;
  }

  @PostMapping
  @Operation(summary = "Create a new cart for a customer")
  public ResponseEntity<CartResponse> create(@Valid @RequestBody CartCreateRequest req,
      UriComponentsBuilder ucb) {
    CartResponse created = service.createCart(req);
    var location = ucb.path("/api/v1/carts/{id}").buildAndExpand(created.id()).toUri();
    return ResponseEntity.created(location).body(created);
  }

  @GetMapping("/{cartId}")
  public CartResponse get(@PathVariable("cartId") Long cartId) {
    return service.getCart(cartId);
  }

  @PostMapping("/{cartId}/items")
  public ResponseEntity<CartResponse> addItem(@PathVariable("cartId") Long cartId,
      @Valid @RequestBody AddCartItemRequest req) {
    return ResponseEntity.status(201).body(service.addItem(cartId, req));
  }

  @PatchMapping("/{cartId}/items/{itemId}")
  public CartResponse updateQty(@PathVariable("cartId") Long cartId,
      @PathVariable("itemId") Long itemId,
      @Valid @RequestBody UpdateCartItemQtyRequest req) {
    return service.updateItemQty(cartId, itemId, req);
  }

  @DeleteMapping("/{cartId}/items/{itemId}")
  public ResponseEntity<Void> remove(@PathVariable("cartId") Long cartId,
      @PathVariable("itemId") Long itemId) {
    service.removeItem(cartId, itemId);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{cartId}/checkout")
  public ResponseEntity<CheckoutResponse> checkout(@PathVariable("cartId") Long cartId) {
    return ResponseEntity.status(201).body(service.checkout(cartId));
  }
}
