package com.ecommerce.products;

public class ElectronicsProduct extends Product {
    public ElectronicsProduct(String id, String name, double price, String desc, int stock) {
        super(id,name,price,desc,stock);
    }

    public double calculateDiscount() {
        return price * 0.10;
    }
}
