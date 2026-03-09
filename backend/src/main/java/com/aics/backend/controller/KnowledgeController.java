package com.aics.backend.controller;

import com.aics.backend.common.Result;
import com.aics.backend.dto.KnowledgeRequest;
import com.aics.backend.entity.KnowledgeBase;
import com.aics.backend.service.KnowledgeBaseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
@RequiredArgsConstructor
public class KnowledgeController {

    private final KnowledgeBaseService knowledgeBaseService;

    @GetMapping
    public Result<List<KnowledgeBase>> list(@RequestParam(required = false) String keyword) {
        return Result.success(knowledgeBaseService.list(keyword));
    }

    @GetMapping("/{id}")
    public Result<KnowledgeBase> getById(@PathVariable Long id) {
        return Result.success(knowledgeBaseService.getById(id));
    }

    @PostMapping
    public Result<KnowledgeBase> create(@Valid @RequestBody KnowledgeRequest request) {
        return Result.success(knowledgeBaseService.create(toEntity(request)));
    }

    @PutMapping("/{id}")
    public Result<KnowledgeBase> update(@PathVariable Long id, @Valid @RequestBody KnowledgeRequest request) {
        return Result.success(knowledgeBaseService.update(id, toEntity(request)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        knowledgeBaseService.delete(id);
        return Result.success(null);
    }

    private KnowledgeBase toEntity(KnowledgeRequest request) {
        KnowledgeBase knowledgeBase = new KnowledgeBase();
        knowledgeBase.setQuestion(request.getQuestion());
        knowledgeBase.setAnswer(request.getAnswer());
        knowledgeBase.setCategory(request.getCategory());
        knowledgeBase.setEnabled(request.getEnabled());
        return knowledgeBase;
    }
}
