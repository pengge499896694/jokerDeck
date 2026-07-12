package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.AnnouncementRow;
import com.example.codexedu.entity.MailSettingRow;
import com.example.codexedu.entity.SaveAnnouncementRequest;
import com.example.codexedu.entity.SaveMailSettingRequest;
import com.example.codexedu.entity.SubscriberRow;
import com.example.codexedu.service.NotificationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** 后台：公告管理、手动推送、订阅者管理。 */
@RestController
@RequestMapping("/api/admin/notify")
public class AdminNotificationController {
  private final NotificationService notificationService;

  public AdminNotificationController(NotificationService notificationService) {
    this.notificationService = notificationService;
  }

  // ---------- 公告管理 ----------

  @GetMapping("/announcements")
  public ApiResponse<List<AnnouncementRow>> announcements() {
    return ApiResponse.ok(notificationService.announcements());
  }

  @GetMapping("/announcements/{id}")
  public ApiResponse<AnnouncementRow> announcement(@PathVariable long id) {
    return ApiResponse.ok(notificationService.announcement(id));
  }

  @PostMapping("/announcements")
  public ApiResponse<AnnouncementRow> create(@Valid @RequestBody SaveAnnouncementRequest request) {
    return ApiResponse.ok(notificationService.createAnnouncement(request));
  }

  @PutMapping("/announcements/{id}")
  public ApiResponse<AnnouncementRow> update(@PathVariable long id, @Valid @RequestBody SaveAnnouncementRequest request) {
    return ApiResponse.ok(notificationService.updateAnnouncement(id, request));
  }

  @PatchMapping("/announcements/{id}/status")
  public ApiResponse<AnnouncementRow> updateStatus(@PathVariable long id, @RequestBody Map<String, String> body) {
    return ApiResponse.ok(notificationService.updateStatus(id, body.get("status")));
  }

  @PostMapping("/announcements/{id}/push")
  public ApiResponse<Map<String, Object>> push(@PathVariable long id,
                                               @RequestBody(required = false) Map<String, Object> body) {
    List<String> targets = null;
    if (body != null && body.get("emails") instanceof List<?> list) {
      targets = list.stream().map(String::valueOf).toList();
    }
    int count = notificationService.pushAnnouncement(id, targets);
    return ApiResponse.ok(Map.of("recipients", count));
  }

  @DeleteMapping("/announcements/{id}")
  public ApiResponse<Void> delete(@PathVariable long id) {
    notificationService.deleteAnnouncement(id);
    return ApiResponse.ok(null);
  }

  // ---------- 订阅者管理 ----------

  @GetMapping("/subscribers")
  public ApiResponse<List<SubscriberRow>> subscribers() {
    return ApiResponse.ok(notificationService.subscribers());
  }

  @PostMapping("/subscribers")
  public ApiResponse<Void> addSubscriber(@RequestBody Map<String, String> body) {
    notificationService.addSubscriberByAdmin(body.get("email"));
    return ApiResponse.ok(null);
  }

  @PatchMapping("/subscribers/{id}/status")
  public ApiResponse<Void> updateSubscriberStatus(@PathVariable long id, @RequestBody Map<String, String> body) {
    notificationService.updateSubscriberStatus(id, body.get("status"));
    return ApiResponse.ok(null);
  }

  @DeleteMapping("/subscribers/{id}")
  public ApiResponse<Void> deleteSubscriber(@PathVariable long id) {
    notificationService.deleteSubscriber(id);
    return ApiResponse.ok(null);
  }

  // ---------- 邮件设置 ----------

  @GetMapping("/mail-settings")
  public ApiResponse<MailSettingRow> mailSettings() {
    return ApiResponse.ok(notificationService.mailSettings());
  }

  @PutMapping("/mail-settings")
  public ApiResponse<MailSettingRow> saveMailSettings(@RequestBody SaveMailSettingRequest request) {
    return ApiResponse.ok(notificationService.saveMailSettings(request));
  }

  @PostMapping("/mail-settings/test")
  public ApiResponse<Void> testMail(@RequestBody Map<String, String> body) {
    notificationService.sendTestMail(body.get("email"));
    return ApiResponse.ok(null);
  }
}
