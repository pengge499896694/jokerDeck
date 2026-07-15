package com.example.codexedu.service;

import com.example.codexedu.entity.DocumentRow;
import com.example.codexedu.entity.SaveDocumentRequest;
import com.example.codexedu.mapper.DocumentMapper;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** AI 工具配置文档：后台发布小白文档，前台免费查看，也可推送给订阅者。结构类似公告。 */
@Service
public class DocumentService {
  private final DocumentMapper documentMapper;
  private final BroadcastService broadcastService;

  public DocumentService(DocumentMapper documentMapper, BroadcastService broadcastService) {
    this.documentMapper = documentMapper;
    this.broadcastService = broadcastService;
  }

  // ---------- 前台 ----------

  public List<DocumentRow> publicDocuments() {
    return documentMapper.findActive();
  }

  // ---------- 后台 ----------

  public List<DocumentRow> documents() {
    return documentMapper.findAll();
  }

  public DocumentRow document(long id) {
    DocumentRow row = documentMapper.findById(id);
    if (row == null) throw new IllegalArgumentException("文档不存在");
    return row;
  }

  @Transactional
  public DocumentRow createDocument(SaveDocumentRequest req) {
    String status = (req.status() == null || req.status().isEmpty()) ? "有效" : req.status();
    documentMapper.insert(req.title(), req.category(), req.content(), status,
        req.createdBy() == null ? "" : req.createdBy());
    long id = documentMapper.lastInsertId();
    return documentMapper.findById(id);
  }

  /** 批量新建文档，返回成功条数。 */
  @Transactional
  public int createDocumentsBatch(List<SaveDocumentRequest> list) {
    int ok = 0;
    for (SaveDocumentRequest req : list) {
      if (req == null || req.title() == null || req.title().isBlank()) continue;
      createDocument(req);
      ok++;
    }
    return ok;
  }

  @Transactional
  public DocumentRow updateDocument(long id, SaveDocumentRequest req) {
    DocumentRow existing = documentMapper.findById(id);
    if (existing == null) throw new IllegalArgumentException("文档不存在");
    String status = (req.status() == null || req.status().isEmpty()) ? existing.status() : req.status();
    documentMapper.update(id, req.title(), req.category(), req.content(), status);
    return documentMapper.findById(id);
  }

  public DocumentRow updateStatus(long id, String status) {
    documentMapper.updateStatus(id, status);
    return documentMapper.findById(id);
  }

  public void deleteDocument(long id) {
    documentMapper.delete(id);
  }

  /** 推送文档给订阅者（可按邮箱/分组，去重）。 */
  public int pushDocument(long id, List<String> targets, List<Long> groupIds) {
    DocumentRow row = documentMapper.findById(id);
    if (row == null) throw new IllegalArgumentException("文档不存在");
    String subject = "【JokerDeck】" + row.category() + "：" + row.title();
    String html = buildDocumentHtml(row);
    int count = broadcastService.send(targets, groupIds, subject, html);
    if (count > 0) {
      documentMapper.recordPush(id, count);
    }
    return count;
  }

  private static String buildDocumentHtml(DocumentRow row) {
    String title = escapeHtml(row.title());
    String category = escapeHtml(row.category());
    return "<div style=\"max-width:640px;margin:0 auto;font-family:-apple-system,Segoe UI,Microsoft YaHei,sans-serif;color:#1f2937;\">"
        + "<div style=\"padding:20px 24px;background:linear-gradient(135deg,#3b82f6,#8b5cf6);border-radius:12px 12px 0 0;\">"
        + "<div style=\"font-size:12px;color:rgba(255,255,255,0.85);letter-spacing:1px;\">JokerDeck · " + category + "</div>"
        + "<div style=\"font-size:20px;font-weight:700;color:#fff;margin-top:6px;\">" + title + "</div></div>"
        + "<div style=\"padding:24px;border:1px solid #e5e7eb;border-top:0;border-radius:0 0 12px 12px;font-size:15px;line-height:1.8;\">"
        + row.content()
        + "<hr style=\"margin:24px 0 12px;border:0;border-top:1px solid #eee;\"/>"
        + "<div style=\"font-size:12px;color:#9ca3af;\">本邮件来自 JokerDeck 订阅推送，回复无效。如需退订请在站点操作。</div>"
        + "</div></div>";
  }

  private static String escapeHtml(String s) {
    if (s == null) return "";
    return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
  }
}
