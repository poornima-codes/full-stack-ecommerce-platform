package com.poornima.shop;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataSeeder implements CommandLineRunner {
    private final ProductRepository products;
    public DataSeeder(ProductRepository products){this.products=products;}
    @Override public void run(String... args){
        if(products.count()>0) return;
        add("Everyday Backpack","Lightweight everyday backpack with padded laptop sleeve.","Accessories","49.00",24,"https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=900");
        add("Wireless Headphones","Comfortable over-ear headphones for work and travel.","Electronics","89.00",18,"https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=900");
        add("Minimal Desk Lamp","Adjustable warm-light desk lamp for focused work.","Home","39.00",32,"https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=900");
        add("Classic Sneakers","Versatile low-top sneakers for everyday wear.","Fashion","64.00",15,"https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=900");
        add("Ceramic Coffee Set","A clean, modern set for your daily coffee ritual.","Home","28.00",40,"https://images.unsplash.com/photo-1517256673644-36ad11246d21?w=900");
        add("Smart Watch","A simple smartwatch for activity and notifications.","Electronics","119.00",12,"https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=900");
    }
    private void add(String n,String d,String c,String p,int s,String image){
        Product x=new Product(); x.setName(n); x.setDescription(d); x.setCategory(c);
        x.setPrice(new BigDecimal(p)); x.setStock(s); x.setImageUrl(image); products.save(x);
    }
}
