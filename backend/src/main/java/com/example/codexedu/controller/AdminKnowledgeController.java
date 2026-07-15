package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.KnowledgeRow;
import com.example.codexedu.entity.SaveKnowledgeRequest;
import com.example.codexedu.service.KnowledgeService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** 后台：知识教学文章管理（名词科普等）。 */
@RestController
@RequestMapping("/api/admin/knowledge")
public class AdminKnowledgeController {
  private final KnowledgeService knowledgeService;

  public AdminKnowledgeController(KnowledgeService knowledgeService) {
    this.knowledgeService = knowledgeService;
  }

  @GetMapping
  public ApiResponse<List<KnowledgeRow>> list() {
    return ApiResponse.ok(knowledgeService.articles());
  }

  @GetMapping("/{id}")
  public ApiResponse<KnowledgeRow> get(@PathVariable long id) {
    return ApiResponse.ok(knowledgeService.article(id));
  }

  @PostMapping
  public ApiResponse<KnowledgeRow> create(@Valid @RequestBody SaveKnowledgeRequest request) {
    return ApiResponse.ok(knowledgeService.createArticle(request));
  }

  @PutMapping("/{id}")
  public ApiResponse<KnowledgeRow> update(@PathVariable long id, @Valid @RequestBody SaveKnowledgeRequest request) {
    return ApiResponse.ok(knowledgeService.updateArticle(id, request));
  }

  @PatchMapping("/{id}/status")
  public ApiResponse<KnowledgeRow> updateStatus(@PathVariable long id, @RequestBody Map<String, String> body) {
    return ApiResponse.ok(knowledgeService.updateStatus(id, body.get("status")));
  }

  @DeleteMapping("/{id}")
  public ApiResponse<Void> delete(@PathVariable long id) {
    knowledgeService.deleteArticle(id);
    return ApiResponse.ok(null);
  }
}
