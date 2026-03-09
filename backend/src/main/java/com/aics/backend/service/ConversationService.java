package com.aics.backend.service;

import com.aics.backend.entity.Conversation;
import com.aics.backend.vo.ConversationDetailVO;

import java.util.List;

public interface ConversationService {

    Conversation createConversation(String sessionId, String visitorName, String visitorIp);

    List<Conversation> listConversations();

    ConversationDetailVO getConversationDetail(Long conversationId);

    Conversation getById(Long conversationId);
}
