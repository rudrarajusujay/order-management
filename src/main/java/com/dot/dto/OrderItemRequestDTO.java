package com.dot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemRequestDTO {

    private long itemId;

    private double orderItemPrice;

    private int orderItemQuantity;

    private int discount;

}
