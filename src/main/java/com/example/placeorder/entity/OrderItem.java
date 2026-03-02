package com.example.placeorder.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "order_items")
public class OrderItem {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "order_id", nullable = false)
  private Order order;

  @Column(nullable = false)
  private Long productId;

  @Column(nullable = false, length = 150)
  private String productNameSnapshot;

  @Column(nullable = false)
  private Integer qty;

  @Column(nullable = false, precision = 19, scale = 2)
  private BigDecimal unitPriceSnapshot;

  @Column(nullable = false, precision = 19, scale = 2)
  private BigDecimal lineTotal;
}
