package com.ushnish.ecommerce.controller;

import com.ushnish.ecommerce.model.Product;
import com.ushnish.ecommerce.dto.*;

import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProduct(
            @PathVariable Long id) {

        if (id <= 0) {
            return ResponseEntity.notFound().build();
        }

        ProductResponseDTO product = new ProductResponseDTO(
                id,
                "Laptop",
                75000.0
        );

        return ResponseEntity.ok(product);
    }

    @GetMapping("/search")
    public ResponseEntity<String> searchProduct(
            @RequestParam(required = false) Optional<String> category,
            @RequestParam(required = false) Optional<String> company
        ) {

        if (!category.isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Category parameter is required\n");
        }

        if(company.isPresent()) {
            return ResponseEntity.ok(
                    "Category: " + category.get() + ", Company: " + company.get()+"\n");
        }

        return ResponseEntity.ok(
                "Category: " + category.get());
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @RequestBody ProductRequestDTO product) {

        ProductResponseDTO response = new ProductResponseDTO(
                1L,
                product.getName(),
                product.getPrice()
        );

        return ResponseEntity.status(201)
                .body(response);
    }
}