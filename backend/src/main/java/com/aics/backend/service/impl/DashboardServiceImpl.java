package com.aics.backend.service.impl;

import com.aics.backend.entity.ChatMessage;
import com.aics.backend.entity.Conversation;
import com.aics.backend.entity.DashboardStats;
import com.aics.backend.mapper.ChatMessageMapper;
import com.aics.backend.mapper.ConversationMapper;
import com.aics.backend.mapper.DashboardStatsMapper;
import com.aics.backend.service.DashboardService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final DashboardStatsMapper dashboardStatsMapper;
    private final ConversationMapper conversationMapper;
    private final ChatMessageMapper chatMessageMapper;

    @Override
    public DashboardStats getTodayStats() {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay();

        Integer totalConversations = conversationMapper.selectCount(
                Wrappers.<Conversation>lambdaQuery()
                        .ge(Conversation::getStartTime, start)
                        .lt(Conversation::getStartTime, end)
        ).intValue();

        Integer aiReplyCount = chatMessageMapper.selectCount(
                Wrappers.<ChatMessage>lambdaQuery()
                        .eq(ChatMessage::getRole, "ai")
                        .ge(ChatMessage::getCreateTime, start)
                        .lt(ChatMessage::getCreateTime, end)
        ).intValue();

        Integer humanReplyCount = chatMessageMapper.selectCount(
                Wrappers.<ChatMessage>lambdaQuery()
                        .eq(ChatMessage::getRole, "human")
                        .ge(ChatMessage::getCreateTime, start)
                        .lt(ChatMessage::getCreateTime, end)
        ).intValue();

        BigDecimal satisfactionRate;
        int totalReply = aiReplyCount + humanReplyCount;
        if (totalReply == 0) {
            satisfactionRate = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        } else {
            satisfactionRate = BigDecimal.valueOf(aiReplyCount)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(BigDecimal.valueOf(totalReply), 2, RoundingMode.HALF_UP);
        }

        DashboardStats stats = dashboardStatsMapper.selectOne(
                Wrappers.<DashboardStats>lambdaQuery().eq(DashboardStats::getDate, today)
        );
        if (stats == null) {
            stats = new DashboardStats();
            stats.setDate(today);
        }

        stats.setTotalConversations(totalConversations);
        stats.setAiReplyCount(aiReplyCount);
        stats.setHumanReplyCount(humanReplyCount);
        stats.setSatisfactionRate(satisfactionRate);

        if (stats.getId() == null) {
            dashboardStatsMapper.insert(stats);
        } else {
            dashboardStatsMapper.updateById(stats);
        }

        return stats;
    }
}
