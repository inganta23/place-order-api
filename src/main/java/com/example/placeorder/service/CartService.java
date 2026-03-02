package com.example.placeorder.service;

import com.example.placeorder.dto.*;
import com.example.placeorder.entity.*;
import com.example.placeorder.exception.ConflictException;
import com.example.placeorder.exception.NotFoundException;
import com.example.placeorder.repository.*;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartService {

  private final CartRepository cartRepo;
  private final CartItemRepository cartItemRepo;
  private final ProductRepository productRepo;
  private final OrderRepository orderRepo;

  public CartService(CartRepository cartRepo,
      CartItemRepository cartItemRepo,
      ProductRepository productRepo,
      OrderRepository orderRepo) {
    this.cartRepo = cartRepo;
    this.cartItemRepo = cartItemRepo;
    this.productRepo = productRepo;
    this.orderRepo = orderRepo;
  }

  @Transactional
  public CartResponse createCart(CartCreateRequest req) {
    Cart cart = new Cart();
    cart.setCustomerName(req.customerName());
    cart.setAddress(req.address());
    cart.setStatus(CartStatus.ACTIVE);
    return CartResponse.from(cartRepo.save(cart));
  }

  public CartResponse getCart(Long cartId) {
    Cart cart = cartRepo.findDetailedById(cartId).orElseThrow(() -> new NotFoundException("cart not found"));
    return CartResponse.from(cart);
  }

  @Transactional
  public CartResponse addItem(Long cartId, AddCartItemRequest req) {
    Cart cart = cartRepo.findDetailedById(cartId).orElseThrow(() -> new NotFoundException("cart not found"));
    ensureActive(cart);

    Product product = productRepo.findById(req.productId())
        .orElseThrow(() -> new NotFoundException("product not found"));

    CartItem item = cartItemRepo.findByCart_IdAndProduct_Id(cartId, product.getId()).orElse(null);

    if (item == null) {
      item = new CartItem();
      item.setCart(cart);
      item.setProduct(product);
      item.setQty(req.quantity());
      item.setUnitPriceSnapshot(product.getPrice());
      cart.getItems().add(item);
    } else {
      item.setQty(item.getQty() + req.quantity());
    }

    cartRepo.save(cart);
    return CartResponse.from(cartRepo.findDetailedById(cartId).orElseThrow());
  }

  @Transactional
  public CartResponse updateItemQty(Long cartId, Long itemId, UpdateCartItemQtyRequest req) {
    Cart cart = cartRepo.findDetailedById(cartId).orElseThrow(() -> new NotFoundException("cart not found"));
    ensureActive(cart);

    CartItem item = cart.getItems().stream()
        .filter(i -> i.getId().equals(itemId))
        .findFirst()
        .orElseThrow(() -> new NotFoundException("cart item not found"));

    item.setQty(req.quantity());
    cartRepo.save(cart);
    return CartResponse.from(cartRepo.findDetailedById(cartId).orElseThrow());
  }

  @Transactional
  public void removeItem(Long cartId, Long itemId) {
    Cart cart = cartRepo.findDetailedById(cartId).orElseThrow(() -> new NotFoundException("cart not found"));
    ensureActive(cart);

    boolean removed = cart.getItems().removeIf(i -> i.getId().equals(itemId));
    if (!removed)
      throw new NotFoundException("cart item not found");

    cartRepo.save(cart);
  }

  @Transactional
  public CheckoutResponse checkout(Long cartId) {
    Cart cart = cartRepo.findDetailedById(cartId).orElseThrow(() -> new NotFoundException("cart not found"));
    ensureActive(cart);
    if (cart.getItems().isEmpty())
      throw new ConflictException("cart is empty");

    Order order = new Order();
    order.setCustomerName(cart.getCustomerName());
    order.setAddress(cart.getAddress());

    BigDecimal total = BigDecimal.ZERO;

    for (CartItem ci : cart.getItems()) {
      OrderItem oi = new OrderItem();
      oi.setOrder(order);
      oi.setProductId(ci.getProduct().getId());
      oi.setProductNameSnapshot(ci.getProduct().getName());
      oi.setQty(ci.getQty());
      oi.setUnitPriceSnapshot(ci.getUnitPriceSnapshot());

      BigDecimal lineTotal = ci.getUnitPriceSnapshot().multiply(BigDecimal.valueOf(ci.getQty()));
      oi.setLineTotal(lineTotal);

      order.getItems().add(oi);
      total = total.add(lineTotal);
    }

    order.setTotalAmount(total);
    Order saved = orderRepo.save(order);

    cart.setStatus(CartStatus.CHECKED_OUT);
    cartRepo.save(cart);

    return new CheckoutResponse(saved.getId(), saved.getTotalAmount(), saved.getCreatedAt());
  }

  private void ensureActive(Cart cart) {
    if (cart.getStatus() != CartStatus.ACTIVE) {
      throw new ConflictException("cart already checked out");
    }
  }
}
