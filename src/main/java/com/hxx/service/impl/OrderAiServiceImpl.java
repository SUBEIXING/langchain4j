package com.hxx.service.impl;

import com.alibaba.fastjson.JSON;
import com.hxx.ai.AiAssistant;
import com.hxx.dto.OrderRequest;
import com.hxx.mapper.DishMapper;
import com.hxx.service.OrderAiService;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class OrderAiServiceImpl implements OrderAiService {

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private AiAssistant aiAssistant;

    @Override
    public OrderRequest parseNaturalLanguageOrder(String naturalLanguage) {
        try {
            //获取所有的菜品信息
            String dishesInfo = dishMapper.selectList(null).stream()
                    .map(dish -> String.format("ID:%d - %s,价格:%.2f元", dish.getId(),
                            dish.getName(), dish.getPrice()))
                    .collect(Collectors.joining("\n"));
            //转json订单对象
            BeanOutputConverter<OrderRequest> beanOutputConverter = new BeanOutputConverter<>(OrderRequest.class);
            String format = beanOutputConverter.getFormat();
            //大模型ai响应
            String chat = aiAssistant.chat(naturalLanguage,dishesInfo,format);
            return beanOutputConverter.convert(chat);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("无法解析订单");
        }
    }
}





























