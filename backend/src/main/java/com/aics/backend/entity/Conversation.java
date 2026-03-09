package com.aics.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("conversation")
public class Conversation {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String sessionId;
    private String visitorName;
    private String visitorIp;
    private String status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
