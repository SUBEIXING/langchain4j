package com.hxx.service;

import com.hxx.dto.OrderRequest;

public interface OrderAiService {
    //解析自然语言
    OrderRequest parseNaturalLanguageOrder(String naturalLanguage);
}
