package com.ecommerce;

import java.util.*;
import com.ecommerce.products.*;
import com.ecommerce.cart.*;
import com.ecommerce.orders.*;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        List<Product> products=new ArrayList<>();
        products.add(new ElectronicsProduct("E1","Phone",50000,"",10));
        products.add(new ClothingProduct("C1","TShirt",1000,"",20));
        products.add(new BookProduct("B1","Java Book",800,"",15));

        ShoppingCart cart=new ShoppingCart();

        while(true){
            System.out.println("\n1.View 2.Add 3.Cart 4.Checkout 5.Exit");
            int ch=sc.nextInt();

            if(ch==1){
                for(Product p:products) p.display();
            }
            else if(ch==2){
                System.out.print("Enter ID: ");
                String id=sc.next();
                System.out.print("Qty: ");
                int q=sc.nextInt();

                for(Product p:products){
                    if(p.getId().equals(id)){
                        cart.add(p,q);
                        System.out.println("Added!");
                    }
                }
            }
            else if(ch==3){
                cart.show();
            }
            else if(ch==4){
                Order o=new Order(cart);
                o.show();
            }
            else break;
        }
    }
}
