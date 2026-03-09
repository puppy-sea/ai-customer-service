package com.aics.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatSendResponse {

    private Long conversationId;
    private String replyRole;
    private String reply;
}
