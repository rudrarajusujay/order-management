package com.dot.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orderItems")
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long orderItemId;

    private double orderItemPrice;

    private int orderItemQuantity;

    private int discount;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    public OrderItem(double orderItemPrice, int orderItemQuantity, int discount) {
        this.orderItemPrice = orderItemPrice;
        this.orderItemQuantity = orderItemQuantity;
        this.discount = discount;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "orderItemId=" + orderItemId +
                ", orderItemPrice=" + orderItemPrice +
                ", orderItemQuantity=" + orderItemQuantity +
                ", discount=" + discount +
                '}';
    }
}
