package com.hxx.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxx.domain.OrderItem;
import com.hxx.mapper.OrderItemMapper;
import com.hxx.service.OrderItemService;
import org.springframework.stereotype.Service;

@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem> implements OrderItemService {
}
