package com.aics.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@TableName("dashboard_stats")
public class DashboardStats {

    @TableId(type = IdType.AUTO)
    private Long id;

    private LocalDate date;
    private Integer totalConversations;
    private Integer aiReplyCount;
    private Integer humanReplyCount;
    private BigDecimal satisfactionRate;
}
