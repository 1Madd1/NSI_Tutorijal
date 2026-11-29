package org.example.prompt1.posle_poboljsanja;

import org.example.prompt1.posle_poboljsanja.model.Product;
import org.example.prompt1.posle_poboljsanja.model.Store;
import org.example.prompt1.posle_poboljsanja.repository.ProductRepository;
import org.example.prompt1.posle_poboljsanja.service.ProductService;
import org.example.prompt1.posle_poboljsanja.service.ProductValidator;
import org.example.prompt1.posle_poboljsanja.ui.ProductConsole;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Store 1
        Store store1 = new Store(
                "Maxi",
                Arrays.asList(
                        new Product("Fanta Orange 1.5L", 180),
                        new Product("Fanta Orange 2L", 220),
                        new Product("Coca Cola 1.5L", 190),
                        new Product("Sprite 1.5L", 175)
                )
        );

        // Store 2
        Store store2 = new Store(
                "Idea",
                Arrays.asList(
                        new Product("Fanta Orange 1L", 130),
                        new Product("Fanta Exotic 1.5L", 200),
                        new Product("Coca Cola 2L", 230)
                )
        );

        // Store 3
        Store store3 = new Store(
                "Lidl",
                Arrays.asList(
                        new Product("Fanta Orange 2L", 210),
                        new Product("Pepsi 1.5L", 170),
                        new Product("Fanta Lemon 1.5L", 185)
                )
        );

        // Repository layer
        List<Store> stores = Arrays.asList(
                store1,
                store2,
                store3
        );

        ProductRepository repository =
                new ProductRepository(stores);

        // Service layer
        ProductValidator validator =
                new ProductValidator();

        ProductService productService =
                new ProductService(repository, validator);

        // UI layer
        ProductConsole console =
                new ProductConsole(productService);

        console.start();
    }
}


