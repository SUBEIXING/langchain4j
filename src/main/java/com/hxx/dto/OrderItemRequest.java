package com.hxx.dto;

import lombok.Data;

@Data
public class OrderItemRequest {

    private Integer dishId;//菜品
    private Integer quantity;//菜品数量
    private String specialInstructions;//菜品特殊要求
}
