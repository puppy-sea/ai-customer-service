package com.aics.backend.service;

import com.aics.backend.entity.KnowledgeBase;

import java.util.List;

public interface KnowledgeBaseService {

    KnowledgeBase create(KnowledgeBase knowledgeBase);

    KnowledgeBase update(Long id, KnowledgeBase knowledgeBase);

    void delete(Long id);

    KnowledgeBase getById(Long id);

    List<KnowledgeBase> list(String keyword);

    String matchAnswer(String content);
}
