package com.hxx.dto;

import lombok.Data;

import java.util.List;

//订单
@Data
public class OrderRequest {

    private List<OrderItemRequest> items;
    private String customerName;
    private String customerPhone;
    private String deliveryAddress;
}
