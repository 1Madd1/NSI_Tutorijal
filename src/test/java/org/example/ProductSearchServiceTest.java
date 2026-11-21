package org.example;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductSearchServiceTest {

    private ProductSearchService searchService;
    private List<Store> stores;

    @BeforeEach
    void setUp() {

        searchService = new ProductSearchService();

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

        stores = Arrays.asList(store1, store2);
    }

    // 1. Ispravna pretraga
    @Test
    void shouldFindAllFantaProducts() {

        List<Product> result =
                searchService.searchProductsByName(stores, "Fanta");

        assertEquals(4, result.size());

        assertTrue(result.stream().allMatch(
                p -> p.getName().toLowerCase().contains("fanta")
        ));
    }

    // 2. Pretraga nije osetljiva na velika i mala slova
    @Test
    void shouldIgnoreCaseSensitivity() {

        List<Product> result =
                searchService.searchProductsByName(stores, "FANTA");

        assertEquals(4, result.size());
    }

    // 3. Sortiranje po rastucoj ceni
    @Test
    void shouldSortProductsByAscendingPrice() {

        List<Product> result =
                searchService.searchProductsByName(stores, "Fanta");

        for (int i = 0; i < result.size() - 1; i++) {

            assertTrue(
                    result.get(i).getPrice() <=
                            result.get(i + 1).getPrice()
            );
        }
    }

    // 4. Pogresan naziv proizvoda
    @Test
    void shouldReturnEmptyListWhenProductDoesNotExist() {

        List<Product> result =
                searchService.searchProductsByName(
                        stores,
                        "Sprite"
                );

        assertTrue(result.isEmpty());
    }

    // 5. Prazan unos
    @Test
    void shouldThrowExceptionForEmptyInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> searchService.searchProductsByName(stores, "")
        );
    }

    // 6. Unos koji sadrzi samo razmake
    @Test
    void shouldThrowExceptionForWhitespaceInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> searchService.searchProductsByName(stores, "   ")
        );
    }

    // 7. Null unos
    @Test
    void shouldThrowExceptionForNullInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> searchService.searchProductsByName(stores, null)
        );
    }

    // 8. Prekratak unos
    @Test
    void shouldThrowExceptionForTooShortInput() {

        assertThrows(
                IllegalArgumentException.class,
                () -> searchService.searchProductsByName(stores, "Fan")
        );
    }

    // 9. Unos sa razmacima na pocetku i kraju
    @Test
    void shouldIgnoreSpacesAroundInput() {

        List<Product> result =
                searchService.searchProductsByName(
                        stores,
                        "  Fanta  "
                );

        assertEquals(4, result.size());
    }

    // 10. Prazna lista prodavnica
    @Test
    void shouldReturnEmptyListWhenStoresAreEmpty() {

        List<Product> result =
                searchService.searchProductsByName(
                        Collections.emptyList(),
                        "Fanta"
                );

        assertTrue(result.isEmpty());
    }

    // 11. Null lista prodavnica
    @Test
    void shouldReturnEmptyListWhenStoresAreNull() {

        List<Product> result =
                searchService.searchProductsByName(null, "Fanta");

        assertTrue(result.isEmpty());
    }

    // 12. Proizvod sa najkracim nazivom ima manje od 5 karaktera
    @Test
    void shouldAllowShortInputWhenShortestProductNameIsShort() {

        List<Store> shortNameStores = Arrays.asList(
                new Store(
                        "Test",
                        Arrays.asList(
                                new Product("Cola", 100),
                                new Product("Fanta Orange", 150)
                        )
                )
        );

        List<Product> result =
                searchService.searchProductsByName(
                        shortNameStores,
                        "Cola"
                );

        assertEquals(1, result.size());
    }

    // 13. Unos duzine 5 karaktera
    @Test
    void shouldAllowInputWithExactlyFiveCharacters() {

        List<Product> result =
                searchService.searchProductsByName(stores, "Fanta");

        assertEquals(4, result.size());
    }

    // 14. Provera da ne postoje duplikati u rezultatima
    @Test
    void shouldReturnEachMatchingProductOnce() {

        List<Product> result =
                searchService.searchProductsByName(stores, "Fanta");

        assertEquals(4, result.size());
    }

    // 15. Prodavnica je null
    @Test
    void shouldIgnoreNullStore() {

        List<Store> storesWithNull = Arrays.asList(
                null,
                new Store(
                        "Maxi",
                        Collections.singletonList(
                                new Product("Fanta Orange", 150)
                        )
                )
        );

        List<Product> result =
                searchService.searchProductsByName(
                        storesWithNull,
                        "Fanta"
                );

        assertEquals(1, result.size());
    }

    // 16. Prodavnica nema proizvode
    @Test
    void shouldHandleStoreWithoutProducts() {

        List<Store> storesWithoutProducts = Arrays.asList(
                new Store("Maxi", null)
        );

        List<Product> result =
                searchService.searchProductsByName(
                        storesWithoutProducts,
                        "Fanta"
                );

        assertTrue(result.isEmpty());
    }
}

