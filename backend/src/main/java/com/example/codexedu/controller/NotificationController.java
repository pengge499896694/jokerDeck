package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.AnnouncementRow;
import com.example.codexedu.entity.DocumentRow;
import com.example.codexedu.entity.SendCodeRequest;
import com.example.codexedu.entity.SubscribeRequest;
import com.example.codexedu.entity.WoolTokenPublicRow;
import com.example.codexedu.service.DocumentService;
import com.example.codexedu.service.NotificationService;
import com.example.codexedu.service.WoolTokenService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** 前台：公告浏览、文档、羊毛token、邮箱验证码、订阅 / 退订。 */
@RestController
@RequestMapping("/api/public/notify")
public class NotificationController {
  private final NotificationService notificationService;
  private final DocumentService documentService;
  private final WoolTokenService woolTokenService;

  public NotificationController(NotificationService notificationService, DocumentService documentService,
                                WoolTokenService woolTokenService) {
    this.notificationService = notificationService;
    this.documentService = documentService;
    this.woolTokenService = woolTokenService;
  }

  @GetMapping("/announcements")
  public ApiResponse<List<AnnouncementRow>> announcements() {
    return ApiResponse.ok(notificationService.publicAnnouncements());
  }

  @GetMapping("/documents")
  public ApiResponse<List<DocumentRow>> documents() {
    return ApiResponse.ok(documentService.publicDocuments());
  }

  @GetMapping("/wool-tokens")
  public ApiResponse<List<WoolTokenPublicRow>> woolTokens() {
    return ApiResponse.ok(woolTokenService.publicTokens());
  }

  /** 一键导入 CC Switch：按需返回单个「可用」token 的真实明文与端点，供前台拼装导入 payload。 */
  @GetMapping("/wool-tokens/{id}/ccswitch")
  public ApiResponse<Map<String, String>> woolTokenCcSwitch(@PathVariable long id) {
    return ApiResponse.ok(woolTokenService.ccSwitchPayload(id));
  }

  @GetMapping("/status")
  public ApiResponse<Map<String, String>> status(@RequestParam String email) {
    return ApiResponse.ok(Map.of("status", notificationService.subscriptionStatus(email)));
  }

  @PostMapping("/send-code")
  public ApiResponse<Void> sendCode(@Valid @RequestBody SendCodeRequest request) {
    notificationService.sendCode(request.email());
    return ApiResponse.ok(null);
  }

  @PostMapping("/subscribe")
  public ApiResponse<Void> subscribe(@Valid @RequestBody SubscribeRequest request) {
    notificationService.subscribe(request.email(), request.code());
    return ApiResponse.ok(null);
  }

  @PostMapping("/unsubscribe")
  public ApiResponse<Void> unsubscribe(@RequestBody Map<String, String> body) {
    notificationService.unsubscribe(body.get("email"));
    return ApiResponse.ok(null);
  }
}
