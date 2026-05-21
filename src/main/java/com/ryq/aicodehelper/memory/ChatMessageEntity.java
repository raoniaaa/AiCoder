package com.ryq.aicodehelper.memory;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("chat_memory")
public class ChatMessageEntity {

    @TableId(type = IdType.INPUT)
    private String memoryId;

    private String messages;

    private LocalDateTime updatedAt;
}
