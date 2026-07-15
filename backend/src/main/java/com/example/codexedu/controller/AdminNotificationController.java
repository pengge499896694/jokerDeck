package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.AnnouncementRow;
import com.example.codexedu.entity.MailSettingRow;
import com.example.codexedu.entity.SaveAnnouncementRequest;
import com.example.codexedu.entity.SaveMailSettingRequest;
import com.example.codexedu.entity.SubscriberGroupRow;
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

  @PostMapping("/announcements/batch")
  public ApiResponse<Map<String, Object>> createBatch(@RequestBody List<SaveAnnouncementRequest> requests) {
    int count = notificationService.createAnnouncementsBatch(requests);
    return ApiResponse.ok(Map.of("created", count));
  }

  @PutMapping("/announcements/{id}")
  public ApiResponse<AnnouncementRow> update(@PathVariable long id, @Valid @RequestBody SaveAnnouncementRequest request) {
    return ApiResponse.ok(notificationService.updateAnnouncement(id, request));
  }

  @PatchMapping("/announcements/{id}/status")
  public ApiResponse<AnnouncementRow> updateStatus(@PathVariable long id, @RequestBody Map<String, String> body) {
    return ApiResponse.ok(notificationService.updateStatus(id, body.get("status")));
  }

  @PatchMapping("/announcements/{id}/pinned")
  public ApiResponse<AnnouncementRow> updatePinned(@PathVariable long id, @RequestBody Map<String, Object> body) {
    return ApiResponse.ok(notificationService.updatePinned(id, Boolean.TRUE.equals(body.get("pinned"))));
  }

  @PostMapping("/announcements/{id}/push")
  public ApiResponse<Map<String, Object>> push(@PathVariable long id,
                                               @RequestBody(required = false) Map<String, Object> body) {
    List<String> targets = extractEmails(body);
    List<Long> groupIds = extractGroupIds(body);
    int count = notificationService.pushAnnouncement(id, targets, groupIds);
    return ApiResponse.ok(Map.of("recipients", count));
  }

  static List<String> extractEmails(Map<String, Object> body) {
    if (body != null && body.get("emails") instanceof List<?> list && !list.isEmpty()) {
      return list.stream().map(String::valueOf).toList();
    }
    return null;
  }

  static List<Long> extractGroupIds(Map<String, Object> body) {
    if (body != null && body.get("groupIds") instanceof List<?> list && !list.isEmpty()) {
      return list.stream().map(v -> Long.valueOf(String.valueOf(v).replaceAll("\\..*$", ""))).toList();
    }
    return null;
  }

  @DeleteMapping("/announcements/{id}")
  public ApiResponse<Void> delete(@PathVariable long id) {
    notificationService.deleteAnnouncement(id);
    return ApiResponse.ok(null);
  }

  @PostMapping("/announcements/batch-delete")
  public ApiResponse<Map<String, Object>> batchDelete(@RequestBody Map<String, Object> body) {
    List<Long> ids = extractIds(body);
    int count = notificationService.deleteAnnouncements(ids);
    return ApiResponse.ok(Map.of("deleted", count));
  }

  @PostMapping("/announcements/batch-push")
  public ApiResponse<Map<String, Object>> batchPush(@RequestBody Map<String, Object> body) {
    List<Long> ids = extractIds(body);
    List<String> targets = extractEmails(body);
    List<Long> groupIds = extractGroupIds(body);
    return ApiResponse.ok(notificationService.pushAnnouncementsBatch(ids, targets, groupIds));
  }

  static List<Long> extractIds(Map<String, Object> body) {
    if (body != null && body.get("ids") instanceof List<?> list && !list.isEmpty()) {
      return list.stream().map(v -> Long.valueOf(String.valueOf(v).replaceAll("\\..*$", ""))).toList();
    }
    return List.of();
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

  @PatchMapping("/subscribers/{id}/remark")
  public ApiResponse<Void> updateSubscriberRemark(@PathVariable long id, @RequestBody Map<String, String> body) {
    notificationService.updateSubscriberRemark(id, body.get("remark"));
    return ApiResponse.ok(null);
  }

  @DeleteMapping("/subscribers/{id}")
  public ApiResponse<Void> deleteSubscriber(@PathVariable long id) {
    notificationService.deleteSubscriber(id);
    return ApiResponse.ok(null);
  }

  // ---------- 订阅者分组 ----------

  @GetMapping("/groups")
  public ApiResponse<List<SubscriberGroupRow>> groups() {
    return ApiResponse.ok(notificationService.groups());
  }

  @PostMapping("/groups")
  public ApiResponse<Map<String, Object>> createGroup(@RequestBody Map<String, String> body) {
    long id = notificationService.createGroup(body.get("name"));
    return ApiResponse.ok(Map.of("id", id));
  }

  @PutMapping("/groups/{id}")
  public ApiResponse<Void> renameGroup(@PathVariable long id, @RequestBody Map<String, String> body) {
    notificationService.renameGroup(id, body.get("name"));
    return ApiResponse.ok(null);
  }

  @DeleteMapping("/groups/{id}")
  public ApiResponse<Void> deleteGroup(@PathVariable long id) {
    notificationService.deleteGroup(id);
    return ApiResponse.ok(null);
  }

  @PutMapping("/groups/{id}/members")
  public ApiResponse<Void> setGroupMembers(@PathVariable long id, @RequestBody Map<String, Object> body) {
    List<Long> ids = new java.util.ArrayList<>();
    if (body != null && body.get("subscriberIds") instanceof List<?> list) {
      for (Object v : list) ids.add(Long.valueOf(String.valueOf(v).replaceAll("\\..*$", "")));
    }
    notificationService.setGroupMembers(id, ids);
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
