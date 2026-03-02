package com.example.placeorder.util;

import java.util.Set;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public final class ProductPageable {

  private ProductPageable() {
  }

  private static final Set<String> ALLOWED = Set.of("id", "name", "type", "price", "createdAt", "updatedAt", "version");

  public static Pageable build(int page, int size, String sort) {
    if (sort == null || sort.isBlank() || "string".equalsIgnoreCase(sort)) {
      return PageRequest.of(page, size);
    }

    String[] parts = sort.split(",", 2);
    String property = parts[0].trim();
    String dir = parts.length == 2 ? parts[1].trim() : "asc";

    if (!ALLOWED.contains(property)) {
      return PageRequest.of(page, size);
    }

    Sort.Direction direction = "desc".equalsIgnoreCase(dir) ? Sort.Direction.DESC : Sort.Direction.ASC;
    return PageRequest.of(page, size, Sort.by(direction, property));
  }
}