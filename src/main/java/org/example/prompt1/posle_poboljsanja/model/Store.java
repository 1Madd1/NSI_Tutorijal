package org.example.prompt1.posle_poboljsanja.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Store {

    private final String name;
    private final List<Product> products;

    public Store(String name, List<Product> products) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Store name cannot be empty.");
        }

        this.name = name.trim();
        this.products = new ArrayList<>(products);
    }

    public String getName() {
        return name;
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }
}


