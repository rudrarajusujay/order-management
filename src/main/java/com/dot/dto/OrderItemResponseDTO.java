package com.dot.dto;

import com.dot.model.Item;
import com.dot.model.Order;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemResponseDTO {

    private long orderItemId;

    private long itemId;

    private String itemName;

    private double orderItemPrice;

    private int orderItemQuantity;

    private int discount;

}
