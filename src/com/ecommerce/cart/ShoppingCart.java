package com.ecommerce.cart;

import java.util.*;
import com.ecommerce.products.Product;

public class ShoppingCart {
    List<CartItem> items = new ArrayList<>();

    public void add(Product p, int q){
        items.add(new CartItem(p,q));
    }

    public double total(){
        double t=0;
        for(CartItem i:items) t+=i.total();
        return t;
    }

    public void show(){
        for(CartItem i:items){
            System.out.println(i.getProduct().getName()+" x"+i.getQty()+" = ₹"+i.total());
        }
        System.out.println("Total: ₹"+total());
    }

    public List<CartItem> getItems(){ return items; }
}
