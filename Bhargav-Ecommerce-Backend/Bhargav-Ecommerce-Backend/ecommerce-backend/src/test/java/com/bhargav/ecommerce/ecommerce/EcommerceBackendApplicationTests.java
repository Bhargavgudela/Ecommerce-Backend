package com.bhargav.ecommerce;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class EcommerceBackendApplicationTests {

    @Test
    void contextLoads() {
        assertNotNull(EcommerceBackendApplication.class);
    }
}
