package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.KnowledgeRow;
import com.example.codexedu.service.KnowledgeService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/** 前台：知识教学（名词科普）浏览。 */
@RestController
@RequestMapping("/api/public/knowledge")
public class PublicKnowledgeController {
  private final KnowledgeService knowledgeService;

  public PublicKnowledgeController(KnowledgeService knowledgeService) {
    this.knowledgeService = knowledgeService;
  }

  @GetMapping
  public ApiResponse<List<KnowledgeRow>> list() {
    return ApiResponse.ok(knowledgeService.publicArticles());
  }

  @GetMapping("/{id}")
  public ApiResponse<KnowledgeRow> get(@PathVariable long id) {
    return ApiResponse.ok(knowledgeService.publicArticle(id));
  }
}
