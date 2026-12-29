package com.bhargav.ecommerce.controller;

import com.bhargav.ecommerce.client.FakeStoreClient;
import com.bhargav.ecommerce.client.FakeStoreClient.FakeStoreProduct;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fakestore")
public class FakeStoreController {

    private final FakeStoreClient fakeStoreClient;

    public FakeStoreController(FakeStoreClient fakeStoreClient) {
        this.fakeStoreClient = fakeStoreClient;
    }

    @GetMapping("/products")
    public ResponseEntity<List<FakeStoreProduct>> getExternalProducts() {

        List<FakeStoreProduct> products =
                fakeStoreClient.getProducts();

        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<FakeStoreProduct> getExternalProduct(
            @PathVariable Long id) {

        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().build();
        }

        FakeStoreProduct product =
                fakeStoreClient.getProduct(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }
}
