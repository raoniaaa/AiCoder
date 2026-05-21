package com.ryq.aicodehelper.factory;

import com.ryq.aicodehelper.memory.PersistentChatMemoryStore;
import com.ryq.aicodehelper.service.AiCoderHelperService;
import com.ryq.aicodehelper.tool.WeatherQuestionTool;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiCoderHelperServiceFactory {
    @Resource
    private ChatModel miniMaxChatModel;

    @Resource
    private StreamingChatModel streamingChatModel;

    @Resource
    private PersistentChatMemoryStore persistentChatMemoryStore;

    @Resource
    private ContentRetriever contentRetriever;

    @Resource
    private WeatherQuestionTool weatherQuestionTool;

    @Bean
    public AiCoderHelperService aiCoderHelperService() {
        return AiServices.builder(AiCoderHelperService.class)
                .chatModel(miniMaxChatModel)
                .streamingChatModel(streamingChatModel)
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.builder()
                        .id(memoryId)
                        .maxMessages(10)
                        .chatMemoryStore(persistentChatMemoryStore)
                        .build())
                .contentRetriever(contentRetriever)
                .tools(weatherQuestionTool)
                .build();
    }
}
