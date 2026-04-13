package com.ecommerce.products;

public class ClothingProduct extends Product {
    public ClothingProduct(String id, String name, double price, String desc, int stock) {
        super(id,name,price,desc,stock);
    }

    public double calculateDiscount() {
        return price * 0.15;
    }
}
