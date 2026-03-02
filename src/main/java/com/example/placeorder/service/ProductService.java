package com.example.placeorder.service;

import com.example.placeorder.dto.ProductCreateRequest;
import com.example.placeorder.dto.ProductPatchRequest;
import com.example.placeorder.dto.ProductUpdateRequest;
import com.example.placeorder.entity.Product;
import com.example.placeorder.exception.NotFoundException;
import com.example.placeorder.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

  private final ProductRepository repo;

  public ProductService(ProductRepository repo) {
    this.repo = repo;
  }

  public Page<Product> list(Pageable pageable) {
    return repo.findAll(pageable);
  }

  public Product get(Long id) {
    return repo.findById(id).orElseThrow(() -> new NotFoundException("product not found"));
  }

  @Transactional
  public Product create(ProductCreateRequest req) {
    Product p = new Product();
    p.setName(req.name());
    p.setType(req.type());
    p.setPrice(req.price());
    return repo.save(p);
  }

  @Transactional
  public Product update(Long id, ProductUpdateRequest req) {
    Product p = get(id);
    p.setName(req.name());
    p.setType(req.type());
    p.setPrice(req.price());
    return repo.save(p);
  }

  @Transactional
  public Product patch(Long id, ProductPatchRequest req) {
    Product p = get(id);
    if (req.name() != null) p.setName(req.name());
    if (req.type() != null) p.setType(req.type());
    if (req.price() != null) p.setPrice(req.price());
    return repo.save(p);
  }

  @Transactional
  public void delete(Long id) {
    if (!repo.existsById(id)) throw new NotFoundException("product not found");
    repo.deleteById(id);
  }
}
