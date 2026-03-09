-- Reset demo data for repeatable local testing
DELETE FROM chat_message;
DELETE FROM conversation;
DELETE FROM knowledge_base;
DELETE FROM dashboard_stats;

-- 1) Admin account: admin / admin123
INSERT INTO sys_user (username, password, nickname, avatar, create_time)
VALUES ('admin', 'admin123', '管理员', NULL, NOW())
ON DUPLICATE KEY UPDATE
    password = VALUES(password),
    nickname = VALUES(nickname),
    avatar = VALUES(avatar);

-- 2) Knowledge base mock data (e-commerce customer service)
INSERT INTO knowledge_base (question, answer, category, enabled, create_time, update_time)
VALUES
    ('怎么退货', '退货流程：签收后7天内可在“我的订单-申请售后”提交退货，审核通过后按页面地址寄回，仓库签收后1-3个工作日原路退款。', '售后', 1, NOW(), NOW()),
    ('运费多少', '普通地区满99元包邮，不满99元运费10元；新疆、西藏等偏远地区运费以结算页为准。', '物流', 1, NOW(), NOW()),
    ('怎么开发票', '请在订单详情页点击“申请发票”，填写抬头与税号后提交，发票将在订单完成后24小时内开具并发送至邮箱。', '订单', 1, NOW(), NOW()),
    ('订单多久发货', '现货商品通常在付款后24小时内发出，大促期间可能延迟至48小时；预售商品请以商品页发货时间为准。', '物流', 1, NOW(), NOW()),
    ('可以修改收货地址吗', '未发货订单可在“我的订单”中修改收货地址；如已进入配货或已发货，请联系在线客服协助拦截。', '订单', 1, NOW(), NOW()),
    ('订单可以取消吗', '待付款订单可直接取消；已付款未发货订单可申请取消，退款将在1-3个工作日原路返回。', '订单', 1, NOW(), NOW()),
    ('优惠券怎么使用', '提交订单时在“优惠券”栏选择可用券即可抵扣，优惠券需在有效期内使用且满足对应的门槛金额。', '营销', 1, NOW(), NOW()),
    ('收到商品有质量问题怎么办', '请在签收后7天内提交售后并上传问题图片，我们会优先安排换货或退款，来回运费由平台承担。', '售后', 1, NOW(), NOW()),
    ('支持哪些支付方式', '目前支持微信支付、支付宝、银行卡快捷支付，不支持货到付款。', '支付', 1, NOW(), NOW()),
    ('联系客服时间', '在线客服服务时间为每天 09:00-23:00；非服务时段可留言，我们将在次日优先回复。', '服务', 1, NOW(), NOW());

-- 3) Mock conversations (3 records, each with 3-5 messages)
INSERT INTO conversation (id, session_id, visitor_name, visitor_ip, status, start_time, end_time)
VALUES
    (1001, 'sess_20260309_001', '张女士', '192.168.1.11', 'AI_REPLIED', TIMESTAMP(CURDATE(), '09:10:00'), TIMESTAMP(CURDATE(), '09:14:00')),
    (1002, 'sess_20260309_002', '李先生', '192.168.1.23', 'TRANSFERRED', TIMESTAMP(CURDATE(), '10:25:00'), TIMESTAMP(CURDATE(), '10:33:00')),
    (1003, 'sess_20260309_003', '王同学', '192.168.1.35', 'AI_REPLIED', TIMESTAMP(CURDATE(), '14:05:00'), TIMESTAMP(CURDATE(), '14:11:00'));

INSERT INTO chat_message (conversation_id, role, content, create_time)
VALUES
    (1001, 'visitor', '你好，运费怎么计算？', TIMESTAMP(CURDATE(), '09:10:12')),
    (1001, 'ai', '普通地区满99元包邮，不满99元运费10元；偏远地区以结算页为准。', TIMESTAMP(CURDATE(), '09:10:20')),
    (1001, 'visitor', '我这单88元，凑到99元就免邮吗？', TIMESTAMP(CURDATE(), '09:11:06')),
    (1001, 'ai', '是的，实付金额达到99元即可享受包邮。', TIMESTAMP(CURDATE(), '09:11:16')),

    (1002, 'visitor', '我支付成功了但订单没显示，怎么办？', TIMESTAMP(CURDATE(), '10:25:18')),
    (1002, 'ai', '暂时无法回答您的问题，已转人工客服', TIMESTAMP(CURDATE(), '10:25:26')),
    (1002, 'visitor', '多久能处理好？', TIMESTAMP(CURDATE(), '10:26:02')),
    (1002, 'human', '您好，已为您登记支付异常工单，通常30分钟内恢复，稍后会短信通知您。', TIMESTAMP(CURDATE(), '10:27:10')),
    (1002, 'visitor', '好的，谢谢。', TIMESTAMP(CURDATE(), '10:27:35')),

    (1003, 'visitor', '怎么申请退货？', TIMESTAMP(CURDATE(), '14:05:09')),
    (1003, 'ai', '签收后7天内可在“我的订单-申请售后”发起退货，审核通过后按页面地址寄回。', TIMESTAMP(CURDATE(), '14:05:18')),
    (1003, 'visitor', '退款多久到账？', TIMESTAMP(CURDATE(), '14:06:00')),
    (1003, 'ai', '仓库签收后1-3个工作日原路退款到账。', TIMESTAMP(CURDATE(), '14:06:08'));

-- 4) Today's dashboard data
INSERT INTO dashboard_stats (date, total_conversations, ai_reply_count, human_reply_count, satisfaction_rate)
VALUES (CURDATE(), 50, 42, 8, 92.00)
ON DUPLICATE KEY UPDATE
    total_conversations = VALUES(total_conversations),
    ai_reply_count = VALUES(ai_reply_count),
    human_reply_count = VALUES(human_reply_count),
    satisfaction_rate = VALUES(satisfaction_rate);
