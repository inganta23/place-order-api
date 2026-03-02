package com.example.placeorder.repository;

import com.example.placeorder.entity.CartItem;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
  Optional<CartItem> findByCart_IdAndProduct_Id(Long cartId, Long productId);
}
