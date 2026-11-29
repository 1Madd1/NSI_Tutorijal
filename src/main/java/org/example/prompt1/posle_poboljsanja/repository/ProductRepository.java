package org.example.prompt1.posle_poboljsanja.repository;

import org.example.prompt1.posle_poboljsanja.model.Store;
import org.example.prompt1.posle_poboljsanja.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private final List<Store> stores;

    public ProductRepository(List<Store> stores) {
        this.stores = new ArrayList<>(stores);
    }

    public List<Product> findAllProducts() {
        List<Product> allProducts = new ArrayList<>();

        for (Store store : stores) {
            allProducts.addAll(store.getProducts());
        }

        return allProducts;
    }

    public List<Store> findAllStores() {
        return new ArrayList<>(stores);
    }
}
