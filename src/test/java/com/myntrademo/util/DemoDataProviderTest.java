package com.myntrademo.util;

import com.myntrademo.dto.AuthenticatedUser;
import com.myntrademo.dto.LoginRequest;
import com.myntrademo.dto.catalog.ProductFilterRequest;
import com.myntrademo.dto.catalog.ProductListPageDto;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

class DemoDataProviderTest {

    @Test
    void returnsFallbackProductsForDemoMode() {
        ProductListPageDto page = DemoDataProvider.getFallbackProductListPage(new ProductFilterRequest());

        assertTrue(page.hasProducts());
        assertTrue(page.getTotalProducts() > 0);
    }

    @Test
    void authenticatesDemoCredentials() {
        Optional<AuthenticatedUser> user = DemoDataProvider.authenticateDemoUser(
                new LoginRequest("demo@myntrademo.com", "demo123")
        );

        assertTrue(user.isPresent());
    }
}
