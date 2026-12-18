package com.dot.builder;

import com.dot.constants.OrderStatus;
import com.dot.dto.NewOrderRequestDTO;
import com.dot.dto.OrderItemRequestDTO;
import com.dot.dto.OrderItemResponseDTO;
import com.dot.dto.OrderResponseDTO;
import com.dot.model.Order;
import com.dot.model.OrderItem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderBuilder {

    public static Order buildOrderFromOrderRequestDTO(NewOrderRequestDTO newOrderRequestDTO){
        List<OrderItemRequestDTO> orderItemRequestDTOS = newOrderRequestDTO.getOrderItemRequestDTO();

        List<OrderItem> orderItemsList = new ArrayList<OrderItem>();

        for(OrderItemRequestDTO orderItemRequestDTO : orderItemRequestDTOS){
            OrderItem orderItem = OrderItemBuilder.buildOrderItemFromOrderItemRequestDTO(orderItemRequestDTO);
            orderItemsList.add(orderItem);
        }

        return Order.builder()
                .name(newOrderRequestDTO.getName())
                .dateOfOrder(LocalDate.now())
                .numberOfItems(newOrderRequestDTO.getNumberOfItems())
                .totalPrice(newOrderRequestDTO.getTotalPrice())
                .orderStatus(OrderStatus.PLACED)
                .orderItems(orderItemsList)
                .build();
    }

    public static OrderResponseDTO buildOrderResponseDTOFromOrder(Order order){

        List<OrderItem> orderItems = order.getOrderItems();

        List<OrderItemResponseDTO> orderItemResponseDTOList = new ArrayList<OrderItemResponseDTO>();

        for(OrderItem orderItem : orderItems){
            OrderItemResponseDTO orderItemResponseDTO = OrderItemBuilder.buildOrderItemResponseDTOFromOrderItem(orderItem);
            orderItemResponseDTOList.add(orderItemResponseDTO);

        }

        return OrderResponseDTO.builder()
                .orderId(order.getOrderId())
                .name(order.getName())
                .dateOfOrder(order.getDateOfOrder())
                .numberOfItems(order.getNumberOfItems())
                .totalPrice(order.getTotalPrice())
                .orderStatus(order.getOrderStatus())
                .orderItemResponseDTOs(orderItemResponseDTOList)
                .build();
    }
}
