package com.aics.backend.service.impl;

import com.aics.backend.entity.ChatMessage;
import com.aics.backend.entity.Conversation;
import com.aics.backend.exception.BizException;
import com.aics.backend.mapper.ChatMessageMapper;
import com.aics.backend.mapper.ConversationMapper;
import com.aics.backend.service.ConversationService;
import com.aics.backend.vo.ConversationDetailVO;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConversationServiceImpl implements ConversationService {

    private final ConversationMapper conversationMapper;
    private final ChatMessageMapper chatMessageMapper;

    @Override
    public Conversation createConversation(String sessionId, String visitorName, String visitorIp) {
        Conversation conversation = new Conversation();
        conversation.setSessionId(StringUtils.hasText(sessionId) ? sessionId : UUID.randomUUID().toString().replace("-", ""));
        conversation.setVisitorName(StringUtils.hasText(visitorName) ? visitorName : "访客");
        conversation.setVisitorIp(visitorIp);
        conversation.setStatus("OPEN");
        conversation.setStartTime(LocalDateTime.now());

        conversationMapper.insert(conversation);
        return conversation;
    }

    @Override
    public List<Conversation> listConversations() {
        return conversationMapper.selectList(
                Wrappers.<Conversation>lambdaQuery().orderByDesc(Conversation::getStartTime)
        );
    }

    @Override
    public ConversationDetailVO getConversationDetail(Long conversationId) {
        Conversation conversation = getById(conversationId);
        List<ChatMessage> messages = chatMessageMapper.selectList(
                Wrappers.<ChatMessage>lambdaQuery()
                        .eq(ChatMessage::getConversationId, conversationId)
                        .orderByAsc(ChatMessage::getCreateTime)
        );
        return new ConversationDetailVO(conversation, messages);
    }

    @Override
    public Conversation getById(Long conversationId) {
        Conversation conversation = conversationMapper.selectById(conversationId);
        if (conversation == null) {
            throw new BizException(404, "会话不存在");
        }
        return conversation;
    }
}
