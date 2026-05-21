package com.ryq.aicodehelper.service;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.chat.request.json.JsonArraySchema;
import dev.langchain4j.model.chat.request.json.JsonObjectSchema;
import dev.langchain4j.model.chat.request.json.JsonSchema;
import dev.langchain4j.model.chat.request.json.JsonStringSchema;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static dev.langchain4j.model.chat.request.ResponseFormatType.JSON;

@Service
@Slf4j
public class AiCoderHelper {
    @Resource
    private ChatModel minimaxChatModel;

    public String chat(String message) {
        UserMessage userMessage = new UserMessage(message);
        ChatResponse chatResponse = minimaxChatModel.chat(userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI输出: {}", aiMessage);
        return aiMessage.text();
    }

    public String chatWithMessage(UserMessage userMessage) {
        ChatResponse chatResponse = minimaxChatModel.chat(userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI输出: {}", aiMessage);
        return aiMessage.text();
    }

    public String chatForReport(String userMessage) {
        ResponseFormat responseFormat = ResponseFormat.builder()
                .type(JSON)
                .jsonSchema(JsonSchema.builder()
                        .name("Report")
                        .rootElement(JsonObjectSchema.builder()
                                .addStringProperty("name")
                                .addProperty("suggestionList", JsonArraySchema.builder()
                                        .items(JsonStringSchema.builder().build())
                                        .build())
                                .required("name", "suggestionList")
                                .build())
                        .build())
                .build();
        ChatRequest chatRequest = ChatRequest.builder()
                .responseFormat(responseFormat)
                .messages(new UserMessage("请为我生成学习报告：" + userMessage))
                .build();
        ChatResponse chatResponse = minimaxChatModel.chat(chatRequest);
        return chatResponse.aiMessage().text();
    }
}
