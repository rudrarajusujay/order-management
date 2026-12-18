package com.dot.controller;

import com.dot.dto.NewOrderRequestDTO;
import com.dot.dto.OrderResponseDTO;
import com.dot.model.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @PostMapping("/new")
    public OrderResponseDTO placeOrder(@RequestBody NewOrderRequestDTO newOrderRequestDTO){

    }
}
