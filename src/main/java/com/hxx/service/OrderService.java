package com.hxx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hxx.domain.Order;
import com.hxx.dto.OrderRequest;

public interface OrderService extends IService<Order> {

    Order createOrder(OrderRequest orderRequest);
}
