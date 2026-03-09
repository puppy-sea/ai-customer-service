package com.aics.backend.controller;

import com.aics.backend.common.Result;
import com.aics.backend.dto.ChatSendRequest;
import com.aics.backend.dto.ChatSendResponse;
import com.aics.backend.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/send")
    public Result<ChatSendResponse> send(@Valid @RequestBody ChatSendRequest request) {
        return Result.success(chatService.sendMessage(request));
    }
}
