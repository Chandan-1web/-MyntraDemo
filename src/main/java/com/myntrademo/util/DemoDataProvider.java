package com.myntrademo.util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.myntrademo.dto.AuthenticatedUser;
import com.myntrademo.dto.LoginRequest;
import com.myntrademo.dto.catalog.ProductCardDto;
import com.myntrademo.dto.catalog.ProductFilterRequest;
import com.myntrademo.dto.catalog.ProductListPageDto;

public final class DemoDataProvider {

    private DemoDataProvider() {
    }

    public static ProductListPageDto getFallbackProductListPage(ProductFilterRequest filterRequest) {
        List<ProductCardDto> products = new ArrayList<>();

        ProductCardDto product = new ProductCardDto();
        product.setProductId(1L);
        product.setProductName("Classic Formal Shirt");
        product.setBrandName("UrbanThread");
        product.setCategoryName("Men");
        product.setBasePrice(new BigDecimal("1499"));
        product.setSellingPrice(new BigDecimal("899"));
        product.setDiscountPercent(40);
        product.setPrimaryImageUrl("/assets/images/products/classic-shirt.svg");
        products.add(product);

        return new ProductListPageDto(products, 1, 1, products.size());
    }

    public static Optional<AuthenticatedUser> authenticateDemoUser(LoginRequest loginRequest) {
        String email = ValidationUtil.clean(loginRequest.getEmail());
        String password = loginRequest.getPassword();

        if ("demo@myntrademo.com".equalsIgnoreCase(email) && "demo123".equals(password)) {
            return Optional.of(new AuthenticatedUser(
                    1L,
                    "Demo User",
                    email,
                    "CUSTOMER"
            ));
        }

        return Optional.empty();
    }
}
