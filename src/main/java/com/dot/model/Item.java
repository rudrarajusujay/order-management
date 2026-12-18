package com.dot.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long itemId;

    @Column(nullable = false)
    private String itemName;

    private String category;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private int quantity;

    private int discount;

    private double rating;

    private String brand;

    public Item(String itemName, String category, double price, int quantity, int discount, double rating, String brand) {
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;
        this.rating = rating;
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Item{" +
                "brand='" + brand + '\'' +
                ", itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", discount=" + discount +
                ", rating=" + rating +
                '}';
    }
}
