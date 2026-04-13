package com.ecommerce.products;

public class BookProduct extends Product {
    public BookProduct(String id, String name, double price, String desc, int stock) {
        super(id,name,price,desc,stock);
    }

    public double calculateDiscount() {
        return price * 0.10;
    }
}
