package com.aics.backend.service;

import com.aics.backend.dto.ChatSendRequest;
import com.aics.backend.dto.ChatSendResponse;

public interface ChatService {

    ChatSendResponse sendMessage(ChatSendRequest request);
}
