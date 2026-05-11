package com.hxx.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxx.domain.Dish;
import com.hxx.domain.Order;
import com.hxx.domain.OrderItem;
import com.hxx.dto.OrderRequest;
import com.hxx.mapper.OrderMapper;
import com.hxx.service.DishService;
import com.hxx.service.OrderItemService;
import com.hxx.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private DishService dishService;

    @Autowired
    private OrderItemService orderItemService;

    @Override
    public Order createOrder(OrderRequest orderRequest) {
        //封装客户信息
        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerPhone(orderRequest.getCustomerPhone());
        order.setDeliveryAddress(orderRequest.getDeliveryAddress());

        //处理订单
        List<OrderItem> orderItems = orderRequest.getItems().stream()
                .map(item -> {
                    //获取菜品
                    Dish dish = dishService.getById(item.getDishId());
                    if (dish == null) {
                        throw new RuntimeException("菜品不存在");
                    }
                    //创建订单项
                    OrderItem orderItem = new OrderItem();
                    orderItem.setDishName(dish.getName());
                    orderItem.setQuantity(item.getQuantity());
                    orderItem.setPrice(dish.getPrice());
                    orderItem.setSpecialInstructions(item.getSpecialInstructions());
                    return orderItem;
                }).collect(Collectors.toList());
        //计算金额
        BigDecimal totalAmount = orderItems.stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(totalAmount);
        orderMapper.insert(order);
        order.setOrderItems(orderItems);
        orderItems.forEach(item->item.setOrderId(order.getId()));
        orderItemService.saveBatch(orderItems);

        return order;
    }
}
