package org.example.prompt1.posle_poboljsanja.service;


import org.example.prompt1.posle_poboljsanja.model.Product;

import java.util.List;

public class ProductValidator {

    public int getMinimumSearchLength(List<Product> products) {

        if (products == null || products.isEmpty()) {
            return 5;
        }

        int shortestNameLength = products.stream()
                .mapToInt(product -> product.getName().length())
                .min()
                .orElse(5);

        return Math.min(5, shortestNameLength);
    }

    public void validateSearchName(
            String searchName,
            List<Product> products) {

        if (searchName == null || searchName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Search name cannot be empty."
            );
        }

        String normalizedName = searchName.trim();

        int minimumLength = getMinimumSearchLength(products);

        if (normalizedName.length() < minimumLength) {
            throw new IllegalArgumentException(
                    "Search name must contain at least "
                            + minimumLength + " characters."
            );
        }
    }
}
