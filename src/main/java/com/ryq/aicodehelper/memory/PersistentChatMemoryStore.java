package com.ryq.aicodehelper.memory;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class PersistentChatMemoryStore implements ChatMemoryStore {

    private final ChatMessageMapper chatMessageMapper;

    public PersistentChatMemoryStore(ChatMessageMapper chatMessageMapper) {
        this.chatMessageMapper = chatMessageMapper;
    }

    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        ChatMessageEntity entity = chatMessageMapper.selectOne(
                new LambdaQueryWrapper<ChatMessageEntity>()
                        .eq(ChatMessageEntity::getMemoryId, memoryId.toString())
        );
        if (entity == null) {
            return List.of();
        }
        return ChatMessageDeserializer.messagesFromJson(entity.getMessages());
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        String json = ChatMessageSerializer.messagesToJson(messages);
        ChatMessageEntity entity = chatMessageMapper.selectOne(
                new LambdaQueryWrapper<ChatMessageEntity>()
                        .eq(ChatMessageEntity::getMemoryId, memoryId.toString())
        );
        if (entity == null) {
            entity = new ChatMessageEntity();
            entity.setMemoryId(memoryId.toString());
            entity.setMessages(json);
            entity.setUpdatedAt(LocalDateTime.now());
            chatMessageMapper.insert(entity);
        } else {
            entity.setMessages(json);
            entity.setUpdatedAt(LocalDateTime.now());
            chatMessageMapper.updateById(entity);
        }
    }

    @Override
    public void deleteMessages(Object memoryId) {
        chatMessageMapper.delete(
                new LambdaQueryWrapper<ChatMessageEntity>()
                        .eq(ChatMessageEntity::getMemoryId, memoryId.toString())
        );
    }
}
