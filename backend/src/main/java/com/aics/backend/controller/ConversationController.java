package com.aics.backend.controller;

import com.aics.backend.common.Result;
import com.aics.backend.entity.Conversation;
import com.aics.backend.service.ConversationService;
import com.aics.backend.vo.ConversationDetailVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
public class ConversationController {

    private final ConversationService conversationService;

    @GetMapping
    public Result<List<Conversation>> listConversations() {
        return Result.success(conversationService.listConversations());
    }

    @GetMapping("/{id}")
    public Result<ConversationDetailVO> getConversationDetail(@PathVariable Long id) {
        return Result.success(conversationService.getConversationDetail(id));
    }
}
