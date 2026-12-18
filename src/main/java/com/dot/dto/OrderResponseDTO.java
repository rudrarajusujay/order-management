package com.dot.dto;

import com.dot.constants.OrderStatus;
import com.dot.model.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDTO {

    private long orderId;

    private String name;

    private LocalDate dateOfOrder;

    private int numberOfItems;

    private double totalPrice;

    private OrderStatus orderStatus;

    private List<OrderItemResponseDTO> orderItemResponseDTOs;
}
