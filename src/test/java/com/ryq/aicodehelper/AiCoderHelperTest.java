package com.ryq.aicodehelper;

import com.ryq.aicodehelper.service.AiCoderHelper;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiCoderHelperTest {
    @Resource
    private AiCoderHelper aiCoderHelper;

    @Test
    void chat() {
        aiCoderHelper.chat("你好，我是程序员冉芸侨");
    }

    @Test
    void chatWithMessage() {
        UserMessage userMessage = UserMessage.from(
                TextContent.from("描述图片"),
                ImageContent.from("https://www.codefather.cn/logo.png")
        );
        aiCoderHelper.chatWithMessage(userMessage);
    }
}
