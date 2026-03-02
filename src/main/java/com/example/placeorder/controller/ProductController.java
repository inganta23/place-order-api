package com.example.placeorder.controller;

import com.example.placeorder.dto.*;
import com.example.placeorder.service.ProductService;
import com.example.placeorder.util.ProductPageable;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/v1/products")
@Tag(name = "Products")
public class ProductController {

  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  @GetMapping
  public Page<ProductResponse> list(
      @RequestParam(name = "page", defaultValue = "0") int page,
      @RequestParam(name = "size", defaultValue = "10") int size,
      @RequestParam(name = "sort", required = false) String sort) {
    Pageable pageable = ProductPageable.build(page, size, sort);
    return service.list(pageable).map(ProductResponse::from);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get product by id")
  public ProductResponse get(@PathVariable("id") Long id) {
    return ProductResponse.from(service.get(id));
  }

  @PostMapping
  @Operation(summary = "Create new product")
  public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductCreateRequest req,
      UriComponentsBuilder ucb) {
    var created = service.create(req);
    var location = ucb.path("/api/v1/products/{id}").buildAndExpand(created.getId()).toUri();
    return ResponseEntity.created(location).body(ProductResponse.from(created));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update product (full)")
  public ProductResponse update(@PathVariable("id") Long id, @Valid @RequestBody ProductUpdateRequest req) {
    return ProductResponse.from(service.update(id, req));
  }

  @PatchMapping("/{id}")
  @Operation(summary = "Update product (partial)")
  public ProductResponse patch(@PathVariable("id") Long id, @Valid @RequestBody ProductPatchRequest req) {
    return ProductResponse.from(service.patch(id, req));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete product")
  public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
