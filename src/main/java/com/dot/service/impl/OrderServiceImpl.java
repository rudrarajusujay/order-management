package com.dot.service.impl;

import com.dot.builder.OrderBuilder;
import com.dot.dao.OrderRepository;
import com.dot.dto.NewOrderRequestDTO;
import com.dot.dto.OrderItemRequestDTO;
import com.dot.dto.OrderResponseDTO;
import com.dot.model.Order;
import com.dot.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    OrderRepository orderRepository;

    @Override
    public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO) {

        Order order = OrderBuilder.buildOrderFromOrderRequestDTO(newOrderRequestDTO);
        Order savedOrder = orderRepository.save(order);

        return OrderBuilder.buildOrderResponseDTOFromOrder(savedOrder);
    }
}
