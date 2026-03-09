package com.aics.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatSendRequest {

    private Long conversationId;
    private String sessionId;
    private String visitorName;
    private String visitorIp;

    @NotBlank(message = "消息内容不能为空")
    private String content;
}
