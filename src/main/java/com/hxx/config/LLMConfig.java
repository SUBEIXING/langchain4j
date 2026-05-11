package com.hxx.config;

import com.hxx.ai.AiAssistant;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LLMConfig {

    //大模型
    @Bean
    public ChatLanguageModel chatLanguageModel(){
        return OllamaChatModel.builder()
                .modelName("qwen2.5:7b")
                .baseUrl("http://localhost:11434")
                .build();
    }

    @Bean
    public AiAssistant legalAssiatant(ChatLanguageModel chatLanguageModel){
        return AiServices.builder(AiAssistant.class)
                .chatLanguageModel(chatLanguageModel)
                .build();
    }
}
