package com.hxx.controller;

import com.hxx.domain.Order;
import com.hxx.dto.OrderRequest;
import com.hxx.service.OrderAiService;
import com.hxx.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderAiService orderAiService;

    //ai处理订单
    @PostMapping("/natural-language")
    public ResponseEntity<Order> createOrderFromNaturalLanguage(@RequestBody String languageInput){
        OrderRequest orderRequest = orderAiService.parseNaturalLanguageOrder(languageInput);
        Order order = orderService.createOrder(orderRequest);
        return ResponseEntity.ok(order);
    }
}





















































