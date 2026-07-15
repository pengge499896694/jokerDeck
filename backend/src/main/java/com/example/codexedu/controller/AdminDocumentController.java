package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.DocumentRow;
import com.example.codexedu.entity.SaveDocumentRequest;
import com.example.codexedu.service.DocumentService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** 后台：AI 工具配置文档管理 + 推送。 */
@RestController
@RequestMapping("/api/admin/documents")
public class AdminDocumentController {
  private final DocumentService documentService;

  public AdminDocumentController(DocumentService documentService) {
    this.documentService = documentService;
  }

  @GetMapping
  public ApiResponse<List<DocumentRow>> list() {
    return ApiResponse.ok(documentService.documents());
  }

  @GetMapping("/{id}")
  public ApiResponse<DocumentRow> get(@PathVariable long id) {
    return ApiResponse.ok(documentService.document(id));
  }

  @PostMapping
  public ApiResponse<DocumentRow> create(@Valid @RequestBody SaveDocumentRequest request) {
    return ApiResponse.ok(documentService.createDocument(request));
  }

  @PostMapping("/batch")
  public ApiResponse<Map<String, Object>> createBatch(@RequestBody List<SaveDocumentRequest> requests) {
    int count = documentService.createDocumentsBatch(requests);
    return ApiResponse.ok(Map.of("created", count));
  }

  @PutMapping("/{id}")
  public ApiResponse<DocumentRow> update(@PathVariable long id, @Valid @RequestBody SaveDocumentRequest request) {
    return ApiResponse.ok(documentService.updateDocument(id, request));
  }

  @PatchMapping("/{id}/status")
  public ApiResponse<DocumentRow> updateStatus(@PathVariable long id, @RequestBody Map<String, String> body) {
    return ApiResponse.ok(documentService.updateStatus(id, body.get("status")));
  }

  @PostMapping("/{id}/push")
  public ApiResponse<Map<String, Object>> push(@PathVariable long id,
                                               @RequestBody(required = false) Map<String, Object> body) {
    List<String> targets = AdminNotificationController.extractEmails(body);
    List<Long> groupIds = AdminNotificationController.extractGroupIds(body);
    int count = documentService.pushDocument(id, targets, groupIds);
    return ApiResponse.ok(Map.of("recipients", count));
  }

  @DeleteMapping("/{id}")
  public ApiResponse<Void> delete(@PathVariable long id) {
    documentService.deleteDocument(id);
    return ApiResponse.ok(null);
  }
}
