package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.SaveWoolTokenRequest;
import com.example.codexedu.entity.WoolTokenRow;
import com.example.codexedu.service.WoolTokenService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** 后台：羊毛可用 token 管理（含完整明文，仅后台可见）。 */
@RestController
@RequestMapping("/api/admin/wool-tokens")
public class AdminWoolTokenController {
  private final WoolTokenService woolTokenService;

  public AdminWoolTokenController(WoolTokenService woolTokenService) {
    this.woolTokenService = woolTokenService;
  }

  @GetMapping
  public ApiResponse<List<WoolTokenRow>> list() {
    return ApiResponse.ok(woolTokenService.tokens());
  }

  @GetMapping("/{id}")
  public ApiResponse<WoolTokenRow> get(@PathVariable long id) {
    return ApiResponse.ok(woolTokenService.token(id));
  }

  @PostMapping
  public ApiResponse<WoolTokenRow> create(@Valid @RequestBody SaveWoolTokenRequest request) {
    return ApiResponse.ok(woolTokenService.createToken(request));
  }

  @PutMapping("/{id}")
  public ApiResponse<WoolTokenRow> update(@PathVariable long id, @Valid @RequestBody SaveWoolTokenRequest request) {
    return ApiResponse.ok(woolTokenService.updateToken(id, request));
  }

  @PatchMapping("/{id}/status")
  public ApiResponse<WoolTokenRow> updateStatus(@PathVariable long id, @RequestBody Map<String, String> body) {
    return ApiResponse.ok(woolTokenService.updateStatus(id, body.get("status")));
  }

  /** 修改额度后按需推送：body 可含 emails / groupIds（都空则全部已订阅）。 */
  @PostMapping("/{id}/push")
  public ApiResponse<Map<String, Object>> push(@PathVariable long id,
                                               @RequestBody(required = false) Map<String, Object> body) {
    List<String> emails = AdminNotificationController.extractEmails(body);
    List<Long> groupIds = AdminNotificationController.extractGroupIds(body);
    int count = woolTokenService.pushQuotaUpdate(id, emails, groupIds);
    return ApiResponse.ok(Map.of("recipients", count));
  }

  @PostMapping("/import/ccswitch")
  public ApiResponse<WoolTokenRow> importFromCcSwitch(@RequestBody Map<String, String> body) {
    String payload = body.get("payload");
    if (payload == null || payload.isBlank()) {
      throw new IllegalArgumentException("请提供 CC Switch 导入内容");
    }
    return ApiResponse.ok(woolTokenService.importCcSwitch(payload.trim()));
  }

  @DeleteMapping("/{id}")
  public ApiResponse<Void> delete(@PathVariable long id) {
    woolTokenService.deleteToken(id);
    return ApiResponse.ok(null);
  }
}
