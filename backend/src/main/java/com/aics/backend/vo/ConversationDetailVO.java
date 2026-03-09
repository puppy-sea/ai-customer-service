package com.aics.backend.vo;

import com.aics.backend.entity.ChatMessage;
import com.aics.backend.entity.Conversation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConversationDetailVO {

    private Conversation conversation;
    private List<ChatMessage> messages;
}
