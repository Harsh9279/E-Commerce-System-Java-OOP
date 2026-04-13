package com.ecommerce.products;

public abstract class Product {
    protected String id, name, description;
    protected double price;
    protected int stock;

    public Product(String id, String name, double price, String desc, int stock) {
        this.id=id; this.name=name; this.price=price;
        this.description=desc; this.stock=stock;
    }

    public abstract double calculateDiscount();

    public double getFinalPrice() {
        return price - calculateDiscount();
    }

    public String getId(){ return id; }
    public String getName(){ return name; }

    public void display() {
        System.out.println(id+" | "+name+" | ₹"+getFinalPrice());
    }
}
