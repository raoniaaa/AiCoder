package com.ryq.aicodehelper;

import com.ryq.aicodehelper.service.AiCoderHelperService;
import dev.langchain4j.rag.content.Content;
import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

@SpringBootTest
@ActiveProfiles("local")
public class AiCodeHelperServiceTest {
    @Resource
    private AiCoderHelperService aiCoderHelperService;

    @Test
    void chat(){
        String userMessage = "你好，我是程序员ryq，学编程两年半，请帮我制定学习报告";
        String report = aiCoderHelperService.chatForReport("user-001", userMessage);
        System.out.println(report);

    }

    @Test
    void ragTest(){
        String result = aiCoderHelperService.chat("user-001", "Java学习路线有哪些阶段？");
        System.out.println(result);
    }

    @Test
    void chatWithRag(){
        Result<String> result = aiCoderHelperService.chatWithRag("user-001","怎么学习Java？有哪些常见的面试题？");
        String content = result.content();
        List<Content> sources = result.sources();
        System.out.println(content);
        System.out.println(sources);

    }

    @Test
    void chatForWeather(){
        String result = aiCoderHelperService.chatForWeather("user-001", "北京天气如何？");
        System.out.println(result);
    }
}
