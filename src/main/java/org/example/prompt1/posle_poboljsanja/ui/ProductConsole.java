package org.example.prompt1.posle_poboljsanja.ui;


import org.example.prompt1.posle_poboljsanja.model.Product;
import org.example.prompt1.posle_poboljsanja.service.ProductService;

import java.util.List;
import java.util.Scanner;

public class ProductConsole {

    private final ProductService productService;
    private final Scanner scanner;

    public ProductConsole(ProductService productService) {
        this.productService = productService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        System.out.println("=== PRODUCT SEARCH ===");

        while (true) {

            System.out.print(
                    "\nEnter product name (or 'exit' to quit): "
            );

            String searchName = scanner.nextLine();

            if (searchName.trim().equalsIgnoreCase("exit")) {
                System.out.println("Application closed.");
                break;
            }

            try {
                List<Product> results =
                        productService.searchProductsByName(searchName);

                if (results.isEmpty()) {
                    System.out.println(
                            "No products found with that name."
                    );
                } else {
                    System.out.println("\nSearch results:");

                    for (Product product : results) {
                        System.out.println(product);
                    }
                }

            } catch (IllegalArgumentException exception) {
                System.out.println(
                        "Error: " + exception.getMessage()
                );
            }
        }
    }
}
