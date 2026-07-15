package com.example.codexedu.service;

import com.example.codexedu.entity.KnowledgeRow;
import com.example.codexedu.entity.SaveKnowledgeRequest;
import com.example.codexedu.mapper.KnowledgeMapper;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 知识教学：后台维护名词科普类文章（如「K12 是什么」），前台免费查看。结构类似文档。 */
@Service
public class KnowledgeService {
  private final KnowledgeMapper knowledgeMapper;

  public KnowledgeService(KnowledgeMapper knowledgeMapper) {
    this.knowledgeMapper = knowledgeMapper;
  }

  // ---------- 前台 ----------

  public List<KnowledgeRow> publicArticles() {
    return knowledgeMapper.findActive();
  }

  public KnowledgeRow publicArticle(long id) {
    KnowledgeRow row = knowledgeMapper.findById(id);
    if (row == null || !"有效".equals(row.status())) {
      throw new IllegalArgumentException("文章不存在或已下线");
    }
    return row;
  }

  // ---------- 后台 ----------

  public List<KnowledgeRow> articles() {
    return knowledgeMapper.findAll();
  }

  public KnowledgeRow article(long id) {
    KnowledgeRow row = knowledgeMapper.findById(id);
    if (row == null) throw new IllegalArgumentException("文章不存在");
    return row;
  }

  @Transactional
  public KnowledgeRow createArticle(SaveKnowledgeRequest req) {
    String status = (req.status() == null || req.status().isEmpty()) ? "有效" : req.status();
    knowledgeMapper.insert(
        req.title(),
        safe(req.category(), "名词科普"),
        safe(req.summary(), ""),
        req.content() == null ? "" : req.content(),
        status,
        req.sortOrder() == null ? 0 : req.sortOrder(),
        req.createdBy() == null ? "" : req.createdBy());
    long id = knowledgeMapper.lastInsertId();
    return knowledgeMapper.findById(id);
  }

  @Transactional
  public KnowledgeRow updateArticle(long id, SaveKnowledgeRequest req) {
    KnowledgeRow existing = knowledgeMapper.findById(id);
    if (existing == null) throw new IllegalArgumentException("文章不存在");
    String status = (req.status() == null || req.status().isEmpty()) ? existing.status() : req.status();
    knowledgeMapper.update(
        id,
        req.title(),
        safe(req.category(), "名词科普"),
        safe(req.summary(), ""),
        req.content() == null ? "" : req.content(),
        status,
        req.sortOrder() == null ? existing.sortOrder() : req.sortOrder());
    return knowledgeMapper.findById(id);
  }

  public KnowledgeRow updateStatus(long id, String status) {
    knowledgeMapper.updateStatus(id, "有效".equals(status) ? "有效" : "已下线");
    return knowledgeMapper.findById(id);
  }

  public void deleteArticle(long id) {
    knowledgeMapper.delete(id);
  }

  private static String safe(String value, String defaultValue) {
    return (value == null || value.isBlank()) ? defaultValue : value.trim();
  }
}
