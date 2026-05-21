package com.ryq.aicodehelper.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import reactor.core.publisher.Flux;

import java.util.List;

public interface AiCoderHelperService {
    @UserMessage("你是一位编程助手\n\n{{userMessage}}")
    String chat(@MemoryId String memoryId, @V("userMessage") String userMessage);

    @UserMessage("你是一个学习报告生成器。请严格只输出JSON格式，不要输出任何其他内容。JSON格式：{\"name\": \"姓名\", \"suggestionList\": [\"建议1\", \"建议2\"]}\n\n{{userMessage}}")
    String chatForReport(@MemoryId String memoryId, @V("userMessage") String userMessage);

    record Report(String name, List<String> suggestionList) {}

    @UserMessage("你是一个学习报告生成器。请严格只输出JSON格式，不要输出任何其他内容。JSON格式：{\"name\": \"姓名\", \"suggestionList\": [\"建议1\", \"建议2\"]}\n\n{{userMessage}}")
    Result<String> chatWithRag(@MemoryId String memoryId, @V("userMessage") String userMessage);

    @SystemMessage("你是一个生活助手。当用户提到天气相关问题时，你必须调用 searchWeather 工具来获取天气数据，然后将结果返回给用户。注意：传入工具的城市名必须是英文，例如'北京'要传'Beijing'，'伦敦'要传'London'。不要回复对话，不要询问用户，直接调用工具。")
    @UserMessage("{{userMessage}}")
    String chatForWeather(@MemoryId String memoryId, @V("userMessage") String userMessage);

    @UserMessage("你是一位编程助手\n\n{{userMessage}}")
    Flux<String> chatStream(@MemoryId String memoryId, @V("userMessage") String userMessage);

}
