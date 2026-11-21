package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductSearchService {

    public List<Product> searchProductsByName(
            List<Store> stores,
            String searchName) {

        // 1. Provera korisnickog unosa
        if (searchName == null || searchName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Morate uneti naziv proizvoda."
            );
        }

        String normalizedSearchName = searchName.trim().toLowerCase();

        // 2. Provera da li lista prodavnica postoji
        if (stores == null || stores.isEmpty()) {
            return new ArrayList<>();
        }

        // 3. Pronalazenje najkraceg naziva proizvoda
        int shortestProductNameLength = Integer.MAX_VALUE;

        for (Store store : stores) {

            if (store == null || store.getProducts() == null) {
                continue;
            }

            for (Product product : store.getProducts()) {

                if (product == null || product.getName() == null) {
                    continue;
                }

                int currentLength = product.getName().trim().length();

                if (currentLength > 0 &&
                        currentLength < shortestProductNameLength) {

                    shortestProductNameLength = currentLength;
                }
            }
        }

        // 4. Racunanje minimalne dozvoljene duzine
        int minimumLength = Math.min(
                5,
                shortestProductNameLength
        );

        // Ako nema proizvoda, primenjuje se minimum od 5 karaktera
        if (minimumLength == Integer.MAX_VALUE) {
            minimumLength = 5;
        }

        if (normalizedSearchName.length() < minimumLength) {
            throw new IllegalArgumentException(
                    "Naziv mora imati najmanje " +
                            minimumLength + " karaktera."
            );
        }

        // 5. Pretraga svih prodavnica
        List<Product> result = new ArrayList<>();

        for (Store store : stores) {

            if (store == null || store.getProducts() == null) {
                continue;
            }

            for (Product product : store.getProducts()) {

                if (product == null || product.getName() == null) {
                    continue;
                }

                String productName =
                        product.getName().toLowerCase();

                if (productName.contains(normalizedSearchName)) {
                    result.add(product);
                }
            }
        }

        // 6. Sortiranje po rastucoj ceni
        result.sort(Comparator.comparingDouble(Product::getPrice));

        return result;
    }
}

