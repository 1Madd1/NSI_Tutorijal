package org.example.prompt1.posle_poboljsanja.service;

import org.example.prompt1.posle_poboljsanja.model.Product;
import org.example.prompt1.posle_poboljsanja.repository.ProductRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProductService {

    private final ProductRepository productRepository;
    private final ProductValidator productValidator;

    public ProductService(
            ProductRepository productRepository,
            ProductValidator productValidator) {

        this.productRepository = productRepository;
        this.productValidator = productValidator;
    }

    public List<Product> searchProductsByName(String searchName) {

        List<Product> allProducts =
                productRepository.findAllProducts();

        // Validate user input
        productValidator.validateSearchName(
                searchName,
                allProducts
        );

        String normalizedName =
                searchName.trim().toLowerCase();

        // Search products across all stores
        return allProducts.stream()
                .filter(product ->
                        product.getName()
                                .toLowerCase()
                                .contains(normalizedName)
                )
                // Default sorting: ascending price
                .sorted(Comparator.comparingDouble(
                        Product::getPrice
                ))
                .collect(Collectors.toList());
    }
}
