package com.aics.backend.service.impl;

import com.aics.backend.entity.KnowledgeBase;
import com.aics.backend.exception.BizException;
import com.aics.backend.mapper.KnowledgeBaseMapper;
import com.aics.backend.service.KnowledgeBaseService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KnowledgeBaseServiceImpl implements KnowledgeBaseService {

    private final KnowledgeBaseMapper knowledgeBaseMapper;

    @Override
    public KnowledgeBase create(KnowledgeBase knowledgeBase) {
        LocalDateTime now = LocalDateTime.now();
        knowledgeBase.setCreateTime(now);
        knowledgeBase.setUpdateTime(now);
        if (knowledgeBase.getEnabled() == null) {
            knowledgeBase.setEnabled(Boolean.TRUE);
        }

        knowledgeBaseMapper.insert(knowledgeBase);
        return knowledgeBase;
    }

    @Override
    public KnowledgeBase update(Long id, KnowledgeBase knowledgeBase) {
        KnowledgeBase existing = getById(id);
        existing.setQuestion(knowledgeBase.getQuestion());
        existing.setAnswer(knowledgeBase.getAnswer());
        existing.setCategory(knowledgeBase.getCategory());
        existing.setEnabled(knowledgeBase.getEnabled() == null ? Boolean.TRUE : knowledgeBase.getEnabled());
        existing.setUpdateTime(LocalDateTime.now());

        knowledgeBaseMapper.updateById(existing);
        return existing;
    }

    @Override
    public void delete(Long id) {
        int rows = knowledgeBaseMapper.deleteById(id);
        if (rows == 0) {
            throw new BizException(404, "知识库记录不存在");
        }
    }

    @Override
    public KnowledgeBase getById(Long id) {
        KnowledgeBase knowledgeBase = knowledgeBaseMapper.selectById(id);
        if (knowledgeBase == null) {
            throw new BizException(404, "知识库记录不存在");
        }
        return knowledgeBase;
    }

    @Override
    public List<KnowledgeBase> list(String keyword) {
        LambdaQueryWrapper<KnowledgeBase> queryWrapper = Wrappers.lambdaQuery();
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(w -> w
                    .like(KnowledgeBase::getQuestion, keyword)
                    .or()
                    .like(KnowledgeBase::getAnswer, keyword)
                    .or()
                    .like(KnowledgeBase::getCategory, keyword)
            );
        }

        queryWrapper.orderByDesc(KnowledgeBase::getUpdateTime);
        return knowledgeBaseMapper.selectList(queryWrapper);
    }

    @Override
    public String matchAnswer(String content) {
        if (!StringUtils.hasText(content)) {
            return null;
        }

        String trimmed = content.trim();

        KnowledgeBase directMatch = knowledgeBaseMapper.selectOne(
                Wrappers.<KnowledgeBase>lambdaQuery()
                        .eq(KnowledgeBase::getEnabled, true)
                        .like(KnowledgeBase::getQuestion, trimmed)
                        .last("LIMIT 1")
        );
        if (directMatch != null) {
            return directMatch.getAnswer();
        }

        List<KnowledgeBase> allEnabled = knowledgeBaseMapper.selectList(
                Wrappers.<KnowledgeBase>lambdaQuery()
                        .eq(KnowledgeBase::getEnabled, true)
                        .orderByDesc(KnowledgeBase::getUpdateTime)
        );

        String normalized = trimmed.toLowerCase();
        for (KnowledgeBase item : allEnabled) {
            if (!StringUtils.hasText(item.getQuestion())) {
                continue;
            }

            String question = item.getQuestion().trim().toLowerCase();
            if (normalized.contains(question) || question.contains(normalized)) {
                return item.getAnswer();
            }

            String[] tokens = question.split("[\\s,，。！？?;；、]+");
            for (String token : tokens) {
                if (token.length() >= 2 && normalized.contains(token)) {
                    return item.getAnswer();
                }
            }
        }

        return null;
    }
}
