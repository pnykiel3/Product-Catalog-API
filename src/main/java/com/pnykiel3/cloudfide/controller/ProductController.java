package com.pnykiel3.cloudfide.controller;

import com.pnykiel3.cloudfide.dto.ProductRequest;
import com.pnykiel3.cloudfide.dto.ProductResponse;
import com.pnykiel3.cloudfide.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll() {
        return ResponseEntity.ok(
                productService.findAll().stream()
                        .map(ProductResponse::from)
                        .toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ProductResponse.from(productService.findById(id))
        );
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request) {
        return ResponseEntity.ok(
                ProductResponse.from(productService.create(
                        request.name(),
                        request.description(),
                        request.price(),
                        request.producerId(),
                        request.attributes()
                ))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@PathVariable Long id,
                                                  @RequestBody ProductRequest request) {
        return ResponseEntity.ok(
                ProductResponse.from(productService.update(
                        id,
                        request.name(),
                        request.description(),
                        request.price(),
                        request.producerId(),
                        request.attributes()
                ))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}