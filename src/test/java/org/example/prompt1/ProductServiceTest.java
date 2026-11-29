package org.example.prompt1;

import org.example.prompt1.posle_poboljsanja.model.Product;
import org.example.prompt1.posle_poboljsanja.model.Store;
import org.example.prompt1.posle_poboljsanja.repository.ProductRepository;
import org.example.prompt1.posle_poboljsanja.service.ProductService;
import org.example.prompt1.posle_poboljsanja.service.ProductValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {

        Store store1 = new Store(
                "Maxi",
                Arrays.asList(
                        new Product("Fanta Orange 1.5L", 180),
                        new Product("Fanta Orange 2L", 220),
                        new Product("Coca Cola 1.5L", 190)
                )
        );

        Store store2 = new Store(
                "Idea",
                Arrays.asList(
                        new Product("Fanta Exotic 1L", 130),
                        new Product("Fanta Lemon 1.5L", 185),
                        new Product("Sprite 1.5L", 175)
                )
        );

        ProductRepository repository =
                new ProductRepository(
                        Arrays.asList(store1, store2)
                );

        productService = new ProductService(
                repository,
                new ProductValidator()
        );
    }

    @Test
    void shouldFindAllProductsByName() {

        List<Product> results =
                productService.searchProductsByName("Fanta");

        assertEquals(4, results.size());
    }

    @Test
    void shouldSearchCaseInsensitively() {

        List<Product> results =
                productService.searchProductsByName("fAnTa");

        assertEquals(4, results.size());
    }

    @Test
    void shouldSortProductsByAscendingPrice() {

        List<Product> results =
                productService.searchProductsByName("Fanta");

        assertEquals(130, results.get(0).getPrice());
        assertEquals(180, results.get(1).getPrice());
        assertEquals(185, results.get(2).getPrice());
        assertEquals(220, results.get(3).getPrice());
    }

    @Test
    void shouldReturnEmptyListWhenProductDoesNotExist() {

        List<Product> results =
                productService.searchProductsByName("Nutella");

        assertTrue(results.isEmpty());
    }

    @Test
    void shouldRejectEmptyInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.searchProductsByName("")
        );
    }

    @Test
    void shouldRejectNullInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.searchProductsByName(null)
        );
    }

    @Test
    void shouldRejectWhitespaceInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.searchProductsByName("   ")
        );
    }

    @Test
    void shouldRejectInputShorterThanMinimumLength() {

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.searchProductsByName("Fa")
        );
    }

    @Test
    void shouldAllowInputWithExactlyMinimumLength() {

        List<Product> results =
                productService.searchProductsByName("Fanta");

        assertEquals(4, results.size());
    }

    @Test
    void shouldAllowLeadingAndTrailingSpaces() {

        List<Product> results =
                productService.searchProductsByName(" Fanta ");

        assertEquals(4, results.size());
    }

    @Test
    void shouldFindPartialProductName() {

        List<Product> results =
                productService.searchProductsByName("Orange");

        assertEquals(2, results.size());
    }

    @Test
    void shouldHandleProductsWithSamePrice() {

        List<Product> products = Arrays.asList(
                new Product("Fanta Orange", 100),
                new Product("Fanta Lemon", 100)
        );

        ProductRepository repository =
                new ProductRepository(
                        Collections.singletonList(
                                new Store("Test", products)
                        )
                );

        ProductService service = new ProductService(
                repository,
                new ProductValidator()
        );

        List<Product> results =
                service.searchProductsByName("Fanta");

        assertEquals(2, results.size());

        assertEquals(
                results.get(0).getPrice(),
                results.get(1).getPrice()
        );
    }

    @Test
    void shouldHandleEmptyStoreList() {

        ProductService service = new ProductService(
                new ProductRepository(Collections.emptyList()),
                new ProductValidator()
        );

        List<Product> results =
                service.searchProductsByName("Fanta");

        assertTrue(results.isEmpty());
    }
}
