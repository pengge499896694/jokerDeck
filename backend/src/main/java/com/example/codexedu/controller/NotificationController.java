package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.AnnouncementRow;
import com.example.codexedu.entity.SendCodeRequest;
import com.example.codexedu.entity.SubscribeRequest;
import com.example.codexedu.service.NotificationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** 前台：公告浏览、邮箱验证码、订阅 / 退订。 */
@RestController
@RequestMapping("/api/public/notify")
public class NotificationController {
  private final NotificationService notificationService;

  public NotificationController(NotificationService notificationService) {
    this.notificationService = notificationService;
  }

  @GetMapping("/announcements")
  public ApiResponse<List<AnnouncementRow>> announcements() {
    return ApiResponse.ok(notificationService.publicAnnouncements());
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
