package com.dot.service;

import com.dot.dto.NewOrderRequestDTO;
import com.dot.dto.OrderResponseDTO;

public interface OrderService {

    public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO);
}
