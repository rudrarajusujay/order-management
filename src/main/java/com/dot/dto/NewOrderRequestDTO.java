package com.dot.dto;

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
public class NewOrderRequestDTO {

    private String name;

    private int numberOfItems;

    private double totalPrice;

    private List<OrderItemRequestDTO> orderItemRequestDTO;
}
