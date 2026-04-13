package com.ecommerce.orders;

import com.ecommerce.cart.ShoppingCart;

public class Order {
    static int idCounter=1000;
    String id;
    double finalAmount;

    public Order(ShoppingCart cart){
        id="ORD"+(idCounter++);
        finalAmount = cart.total()*1.18;
    }

    public void show(){
        System.out.println("Order ID: "+id);
        System.out.println("Final Amount (GST included): ₹"+finalAmount);
    }
}
