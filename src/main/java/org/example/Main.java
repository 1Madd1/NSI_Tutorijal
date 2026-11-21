package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Store store1 = new Store(
                "Maxi",
                Arrays.asList(
                        new Product("Fanta Orange 1.5L", 180),
                        new Product("Coca Cola 2L", 210),
                        new Product("Fanta Shokata 1.5L", 175)
                )
        );

        Store store2 = new Store(
                "Idea",
                Arrays.asList(
                        new Product("Fanta Exotic 1L", 160),
                        new Product("Pepsi 2L", 190),
                        new Product("Fanta Orange 2L", 220)
                )
        );

        Store store3 = new Store(
                "Lidl",
                Arrays.asList(
                        new Product("Fanta Orange 1L", 150),
                        new Product("Sprite 1.5L", 170)
                )
        );

        List<Store> stores = Arrays.asList(
                store1,
                store2,
                store3
        );

        ProductSearchService searchService =
                new ProductSearchService();

        String searchName = "Fanta";

        try {

            List<Product> results =
                    searchService.searchProductsByName(
                            stores,
                            searchName
                    );

            System.out.println("Rezultati pretrage:");

            for (Product product : results) {
                System.out.println(product);
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Greška: " + e.getMessage());
        }
    }
}

