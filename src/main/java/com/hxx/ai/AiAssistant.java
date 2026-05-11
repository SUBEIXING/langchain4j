package com.hxx.ai;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface AiAssistant {

    @SystemMessage("""
            你是一个智能点餐助手，负责将用户的自然语言点餐内容转换为结构化的订单信息。
            可用的菜品列表如下：
            {{dishes}}
            
            结构化订单信息的格式为：
            {{format}}
            """)
    String chat(@UserMessage String aiPrompt, @V("dishes") String dishes, @V("format") String format);
}
