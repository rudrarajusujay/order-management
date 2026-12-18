package com.dot.builder;

import com.dot.dto.OrderItemRequestDTO;
import com.dot.dto.OrderItemResponseDTO;
import com.dot.model.OrderItem;

public class OrderItemBuilder {

    public static OrderItem buildOrderItemFromOrderItemRequestDTO(OrderItemRequestDTO orderItemRequestDTO){

        return OrderItem.builder()
                .orderItemPrice(orderItemRequestDTO.getOrderItemPrice())
                .orderItemQuantity(orderItemRequestDTO.getOrderItemQuantity())
                .discount(orderItemRequestDTO.getDiscount())
                .build();
    }

    public static OrderItemResponseDTO buildOrderItemResponseDTOFromOrderItem(OrderItem orderItem){

        return OrderItemResponseDTO.builder()
                .orderItemId(orderItem.getOrderItemId())
                .discount(orderItem.getDiscount())
                .orderItemPrice(orderItem.getOrderItemPrice())
                .orderItemQuantity(orderItem.getOrderItemQuantity())
                .orderItemId(orderItem.getItem().getItemId())
                .itemName(orderItem.getItem().getItemName())
                .build();
    }
}
