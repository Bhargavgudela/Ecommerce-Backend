
package com.bhargav.ecommerce.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.math.BigDecimal;
import java.util.List;

@Component
public class FakeStoreClient {

    private final RestClient restClient;

    public FakeStoreClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://fakestoreapi.com")
                .build();
    }

    public List<FakeStoreProduct> getProducts() {
        try {
            List<FakeStoreProduct> products = restClient.get()
                    .uri("/products")
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<FakeStoreProduct>>() {});

            return products == null ? List.of() : products;

        } catch (RestClientException ex) {
            throw new FakeStoreApiException(
                    "Failed to fetch products from FakeStore API.", ex);
        }
    }

    public FakeStoreProduct getProduct(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Product ID must be a positive number.");
        }

        try {
            return restClient.get()
                    .uri("/products/{id}", id)
                    .retrieve()
                    .body(FakeStoreProduct.class);

        } catch (RestClientException ex) {
            throw new FakeStoreApiException(
                    "Failed to fetch product with ID: " + id, ex);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record FakeStoreProduct(
            Long id,
            String title,
            BigDecimal price,
            String description,
            String category,
            String image
    ) {}
}
