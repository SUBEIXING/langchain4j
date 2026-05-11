package com.hxx.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("order_item")
public class OrderItem {
    private Integer id;
    private String dishName;
    private Integer orderId;
    private Integer quantity;
    private BigDecimal price;
    private String specialInstructions;
}
