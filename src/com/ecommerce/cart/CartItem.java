package com.ecommerce.cart;

import com.ecommerce.products.Product;

public class CartItem {
    Product product;
    int qty;

    public CartItem(Product p, int q){ product=p; qty=q; }

    public double total(){
        return product.getFinalPrice()*qty;
    }

    public Product getProduct(){ return product; }
    public int getQty(){ return qty; }
}
