package com.aics.backend.service.impl;

import com.aics.backend.dto.ChatSendRequest;
import com.aics.backend.dto.ChatSendResponse;
import com.aics.backend.entity.ChatMessage;
import com.aics.backend.entity.Conversation;
import com.aics.backend.mapper.ChatMessageMapper;
import com.aics.backend.mapper.ConversationMapper;
import com.aics.backend.service.ChatService;
import com.aics.backend.service.ConversationService;
import com.aics.backend.service.KnowledgeBaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private static final String FALLBACK_REPLY = "暂时无法回答您的问题，已转人工客服";

    private final ChatMessageMapper chatMessageMapper;
    private final ConversationMapper conversationMapper;
    private final ConversationService conversationService;
    private final KnowledgeBaseService knowledgeBaseService;

    @Override
    public ChatSendResponse sendMessage(ChatSendRequest request) {
        Conversation conversation;
        if (request.getConversationId() == null) {
            conversation = conversationService.createConversation(
                    request.getSessionId(),
                    request.getVisitorName(),
                    request.getVisitorIp()
            );
        } else {
            conversation = conversationService.getById(request.getConversationId());
        }

        ChatMessage visitorMessage = new ChatMessage();
        visitorMessage.setConversationId(conversation.getId());
        visitorMessage.setRole("visitor");
        visitorMessage.setContent(request.getContent());
        visitorMessage.setCreateTime(LocalDateTime.now());
        chatMessageMapper.insert(visitorMessage);

        String matchedAnswer = knowledgeBaseService.matchAnswer(request.getContent());
        String reply = matchedAnswer != null ? matchedAnswer : FALLBACK_REPLY;
        String replyRole = matchedAnswer != null ? "ai" : "human";

        ChatMessage replyMessage = new ChatMessage();
        replyMessage.setConversationId(conversation.getId());
        replyMessage.setRole(replyRole);
        replyMessage.setContent(reply);
        replyMessage.setCreateTime(LocalDateTime.now());
        chatMessageMapper.insert(replyMessage);

        conversation.setStatus("ai".equals(replyRole) ? "AI_REPLIED" : "TRANSFERRED");
        conversationMapper.updateById(conversation);

        return new ChatSendResponse(conversation.getId(), replyRole, reply);
    }
}
