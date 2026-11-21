package org.example;

import java.util.ArrayList;
import java.util.List;

public class Store {

    private String name;
    private List<Product> products;

    public Store(String name, List<Product> products) {
        this.name = name;
        this.products = products == null
                ? new ArrayList<>()
                : new ArrayList<>(products);
    }

    public String getName() {
        return name;
    }

    public List<Product> getProducts() {
        return products;
    }
}

