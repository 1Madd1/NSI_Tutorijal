package org.example.prompt1;


import org.example.prompt1.posle_poboljsanja.model.Product;
import org.example.prompt1.posle_poboljsanja.service.ProductValidator;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductValidatorTest {

    private final ProductValidator validator =
            new ProductValidator();

    @Test
    void shouldReturnFiveWhenNoProductsExist() {

        assertEquals(
                5,
                validator.getMinimumSearchLength(
                        Collections.emptyList()
                )
        );
    }

    @Test
    void shouldReturnFiveWhenShortestNameIsLongerThanFive() {

        List<Product> products = Arrays.asList(
                new Product("Fanta Orange", 180),
                new Product("Coca Cola", 190)
        );

        assertEquals(
                5,
                validator.getMinimumSearchLength(products)
        );
    }

    @Test
    void shouldReturnShortestNameLengthWhenShorterThanFive() {

        List<Product> products = Arrays.asList(
                new Product("Milk", 100),
                new Product("Fanta", 180)
        );

        assertEquals(
                4,
                validator.getMinimumSearchLength(products)
        );
    }

    @Test
    void shouldReturnOneWhenShortestNameHasOneCharacter() {

        List<Product> products = Collections.singletonList(
                new Product("A", 100)
        );

        assertEquals(
                1,
                validator.getMinimumSearchLength(products)
        );
    }

    @Test
    void shouldAcceptInputWithShortestNameLength() {

        List<Product> products = Arrays.asList(
                new Product("Milk", 100),
                new Product("Fanta", 180)
        );

        assertDoesNotThrow(
                () -> validator.validateSearchName("Milk", products)
        );
    }

    @Test
    void shouldRejectInputShorterThanShortestProductName() {

        List<Product> products = Arrays.asList(
                new Product("Milk", 100),
                new Product("Fanta", 180)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> validator.validateSearchName("Mil", products)
        );
    }
}
