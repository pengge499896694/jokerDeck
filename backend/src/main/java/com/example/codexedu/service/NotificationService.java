package com.example.codexedu.service;

import com.example.codexedu.entity.AnnouncementRow;
import com.example.codexedu.entity.MailSettingRow;
import com.example.codexedu.entity.SaveAnnouncementRequest;
import com.example.codexedu.entity.SaveMailSettingRequest;
import com.example.codexedu.entity.SubscriberGroupRow;
import com.example.codexedu.entity.SubscriberRow;
import com.example.codexedu.mapper.AnnouncementMapper;
import com.example.codexedu.mapper.EmailCodeMapper;
import com.example.codexedu.mapper.MailSettingMapper;
import com.example.codexedu.mapper.SubscriberGroupMapper;
import com.example.codexedu.mapper.SubscriberMapper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {
  private static final Pattern EMAIL_PATTERN =
      Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,63}$", Pattern.CASE_INSENSITIVE);
  private static final String PASSWORD_MASK = "******";

  private final AnnouncementMapper announcementMapper;
  private final SubscriberMapper subscriberMapper;
  private final EmailCodeMapper emailCodeMapper;
  private final MailSettingMapper mailSettingMapper;
  private final EmailService emailService;
  private final BroadcastService broadcastService;
  private final SubscriberGroupMapper groupMapper;

  public NotificationService(
      AnnouncementMapper announcementMapper,
      SubscriberMapper subscriberMapper,
      EmailCodeMapper emailCodeMapper,
      MailSettingMapper mailSettingMapper,
      EmailService emailService,
      BroadcastService broadcastService,
      SubscriberGroupMapper groupMapper) {
    this.announcementMapper = announcementMapper;
    this.subscriberMapper = subscriberMapper;
    this.emailCodeMapper = emailCodeMapper;
    this.mailSettingMapper = mailSettingMapper;
    this.emailService = emailService;
    this.broadcastService = broadcastService;
    this.groupMapper = groupMapper;
  }

  private static boolean isValidEmail(String email) {
    return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
  }

  public List<AnnouncementRow> publicAnnouncements() {
    expireAnnouncements();
    return announcementMapper.findActive();
  }

  public String subscriptionStatus(String email) {
    if (!isValidEmail(email)) {
      throw new IllegalArgumentException("请填写合法的邮箱地址");
    }
    String status = subscriberMapper.findStatusByEmail(email.trim().toLowerCase());
    return status == null ? "未订阅" : status;
  }

  public void sendCode(String email) {
    if (!isValidEmail(email)) {
      throw new IllegalArgumentException("请填写合法的邮箱地址");
    }
    String normalized = email.trim().toLowerCase();
    String existing = subscriberMapper.findStatusByEmail(normalized);
    if ("已订阅".equals(existing)) {
      throw new IllegalArgumentException("该邮箱已订阅，无需重复订阅");
    }
    if ("已拉黑".equals(existing)) {
      throw new IllegalArgumentException("该邮箱已被管理员限制，无法订阅");
    }
    if (!emailService.isEnabled()) {
      throw new IllegalArgumentException("邮件服务尚未开启，暂时无法发送验证码，请稍后再试或联系管理员");
    }
    if (emailCodeMapper.countRecent(normalized) > 0) {
      throw new IllegalArgumentException("验证码发送过于频繁，请 60 秒后再试");
    }

    String code = generateCode(normalized);
    emailService.send(normalized, "【JokerDeck】订阅验证码", "您的订阅验证码是：" + code + "，10 分钟内有效。");
    emailCodeMapper.insert(normalized, code);
  }

  private String generateCode(String seed) {
    long base = Math.abs((seed + System.nanoTime()).hashCode());
    int num = (int) (base % 1_000_000);
    return String.format("%06d", num);
  }

  @Transactional
  public void subscribe(String email, String code) {
    if (!isValidEmail(email)) {
      throw new IllegalArgumentException("请填写合法的邮箱地址");
    }
    String normalized = email.trim().toLowerCase();
    if ("已拉黑".equals(subscriberMapper.findStatusByEmail(normalized))) {
      throw new IllegalArgumentException("该邮箱已被管理员限制，无法订阅");
    }
    if (emailCodeMapper.countValid(normalized, code) <= 0) {
      throw new IllegalArgumentException("验证码错误或已过期");
    }

    emailCodeMapper.markUsed(normalized, code);
    subscriberMapper.upsertSubscribed(normalized);
    if (emailService.isEnabled()) {
      try {
        emailService.send(normalized, "【JokerDeck】订阅成功", "您已成功订阅羊毛福利与配置更新推送。");
      } catch (Exception ignored) {
      }
    }
  }

  public void unsubscribe(String email) {
    if (email != null) {
      subscriberMapper.unsubscribe(email.trim().toLowerCase());
    }
  }

  public void addSubscriberByAdmin(String email) {
    if (!isValidEmail(email)) {
      throw new IllegalArgumentException("请填写合法的邮箱地址");
    }
    String normalized = email.trim().toLowerCase();
    String status = subscriberMapper.findStatusByEmail(normalized);
    if ("已拉黑".equals(status)) {
      throw new IllegalArgumentException("该邮箱已被拉黑，请先解除拉黑再添加");
    }
    if ("已订阅".equals(status)) {
      throw new IllegalArgumentException("该邮箱已在订阅列表中");
    }
    subscriberMapper.upsertSubscribed(normalized);
  }

  public List<SubscriberRow> subscribers() {
    return subscriberMapper.findAll();
  }

  @Transactional
  public void deleteSubscriber(long id) {
    groupMapper.removeSubscriber(id);
    subscriberMapper.delete(id);
  }

  public void updateSubscriberStatus(long id, String status) {
    if (!"已订阅".equals(status) && !"已退订".equals(status) && !"已拉黑".equals(status)) {
      throw new IllegalArgumentException("非法的订阅状态");
    }
    subscriberMapper.updateStatus(id, status);
  }

  public void updateSubscriberRemark(long id, String remark) {
    subscriberMapper.updateRemark(id, remark == null ? "" : remark.trim());
  }

  public List<SubscriberGroupRow> groups() {
    List<SubscriberGroupRow> result = new ArrayList<>();
    for (SubscriberGroupMapper.GroupBasic group : groupMapper.findAllGroups()) {
      List<Long> memberIds = groupMapper.findMemberIds(group.id);
      result.add(new SubscriberGroupRow(group.id, group.name, group.sortOrder, memberIds.size(), memberIds));
    }
    return result;
  }

  public long createGroup(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("分组名称不能为空");
    }
    SubscriberGroupMapper.GroupBasic group = new SubscriberGroupMapper.GroupBasic(name.trim(), 0);
    try {
      groupMapper.insert(group);
    } catch (org.springframework.dao.DuplicateKeyException e) {
      throw new IllegalArgumentException("分组名称已存在");
    }
    return group.id;
  }

  public void renameGroup(long id, String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("分组名称不能为空");
    }
    groupMapper.rename(id, name.trim());
  }

  @Transactional
  public void deleteGroup(long id) {
    groupMapper.clearMembers(id);
    groupMapper.delete(id);
  }

  @Transactional
  public void setGroupMembers(long groupId, List<Long> subscriberIds) {
    groupMapper.clearMembers(groupId);
    if (subscriberIds != null && !subscriberIds.isEmpty()) {
      List<Long> unique = new ArrayList<>(new LinkedHashSet<>(subscriberIds));
      groupMapper.addMembers(groupId, unique);
    }
  }

  public MailSettingRow mailSettings() {
    MailSettingRow settings = emailService.settings();
    if (settings == null) {
      return null;
    }
    String masked = (settings.password() == null || settings.password().isEmpty()) ? "" : PASSWORD_MASK;
    return new MailSettingRow(
        settings.id(),
        settings.enabled(),
        settings.host(),
        settings.port(),
        settings.username(),
        masked,
        settings.sslEnable(),
        settings.fromName(),
        settings.updatedAt());
  }

  public MailSettingRow saveMailSettings(SaveMailSettingRequest request) {
    MailSettingRow current = emailService.settings();
    String password = request.password();
    if (password == null || password.isEmpty() || PASSWORD_MASK.equals(password)) {
      password = current == null ? "" : current.password();
    }
    int port = (request.port() == null || request.port() <= 0) ? 465 : request.port();
    String host = (request.host() == null || request.host().isBlank()) ? "smtp.qq.com" : request.host().trim();
    String fromName = (request.fromName() == null || request.fromName().isBlank()) ? "JokerDeck" : request.fromName().trim();

    // 先确保 id=1 单例行存在，否则 UPDATE ... WHERE id=1 会命中 0 行导致“保存成功却没存进去”
    mailSettingMapper.ensureSingleton();
    mailSettingMapper.update(
        request.enabled(),
        host,
        port,
        request.username() == null ? "" : request.username().trim(),
        password,
        request.sslEnable(),
        fromName);
    return mailSettings();
  }

  public void sendTestMail(String to) {
    if (!isValidEmail(to)) {
      throw new IllegalArgumentException("请填写合法的测试收件邮箱");
    }
    emailService.sendTest(to.trim().toLowerCase());
  }

  public List<AnnouncementRow> announcements() {
    expireAnnouncements();
    return announcementMapper.findAll();
  }

  public AnnouncementRow announcement(long id) {
    AnnouncementRow row = announcementMapper.findById(id);
    if (row == null) {
      throw new IllegalArgumentException("公告不存在");
    }
    return row;
  }

  @Transactional
  public AnnouncementRow createAnnouncement(SaveAnnouncementRequest request) {
    String status = normalizeAnnouncementStatus(request.status(), "有效");
    announcementMapper.insert(
        request.title(),
        request.category(),
        request.content(),
        status,
        Boolean.TRUE.equals(request.pinned()),
        emptyToNull(request.expiresAt()),
        request.createdBy() == null ? "" : request.createdBy());
    long id = announcementMapper.lastInsertId();
    AnnouncementRow row = announcementMapper.findById(id);
    // 仅当发布(有效) 且管理员显式勾选“同时推送邮件”时才群发；单纯发公告不打扰订阅者
    if ("有效".equals(status) && Boolean.TRUE.equals(request.pushEmail())) {
      // 异步推送：先解析收件人+记录推送数，邮件后台发，避免等 SMTP 发完才返回、邮件没开也不阻断发布
      broadcastOnPublishAsync(id, row);
    }
    return announcementMapper.findById(id);
  }

  /** 发布时的自动推送：不阻塞请求。解析收件人后记录推送数，邮件交给 @Async 后台发送。 */
  private void broadcastOnPublishAsync(long id, AnnouncementRow row) {
    if (!emailService.isEnabled()) {
      return;
    }
    List<String> recipients = broadcastService.resolveRecipients(null, null);
    if (recipients.isEmpty()) {
      return;
    }
    announcementMapper.recordPush(id, recipients.size());
    String subject = "【JokerDeck】" + safeText(row.category()) + "：" + safeText(row.title());
    String html = buildAnnouncementHtml(row);
    emailService.broadcastHtml(recipients, subject, html);
  }

  @Transactional
  public int createAnnouncementsBatch(List<SaveAnnouncementRequest> list) {
    int count = 0;
    for (SaveAnnouncementRequest request : list) {
      if (request == null || request.title() == null || request.title().isBlank()) {
        continue;
      }
      createAnnouncement(request);
      count++;
    }
    return count;
  }

  @Transactional
  public AnnouncementRow updateAnnouncement(long id, SaveAnnouncementRequest request) {
    AnnouncementRow existing = announcementMapper.findById(id);
    if (existing == null) {
      throw new IllegalArgumentException("公告不存在");
    }
    String status = normalizeAnnouncementStatus(request.status(), existing.status());
    boolean pinned = Boolean.TRUE.equals(request.pinned());
    announcementMapper.update(
        id,
        request.title(),
        request.category(),
        request.content(),
        status,
        pinned,
        emptyToNull(request.expiresAt()));
    if (("有效".equals(status) && !"有效".equals(existing.status())) || pinned != existing.pinned()) {
      announcementMapper.bumpReadVersion(id);
    }
    return announcementMapper.findById(id);
  }

  @Transactional
  public AnnouncementRow updateStatus(long id, String status) {
    AnnouncementRow existing = announcementMapper.findById(id);
    if (existing == null) {
      throw new IllegalArgumentException("公告不存在");
    }
    String nextStatus = normalizeAnnouncementStatus(status, "有效");
    announcementMapper.updateStatus(id, nextStatus);
    if ("有效".equals(nextStatus) && !"有效".equals(existing.status())) {
      announcementMapper.bumpReadVersion(id);
    }
    return announcementMapper.findById(id);
  }

  @Transactional
  public AnnouncementRow updatePinned(long id, boolean pinned) {
    AnnouncementRow existing = announcementMapper.findById(id);
    if (existing == null) {
      throw new IllegalArgumentException("公告不存在");
    }
    announcementMapper.updatePinned(id, pinned);
    if (pinned != existing.pinned()) {
      announcementMapper.bumpReadVersion(id);
    }
    return announcementMapper.findById(id);
  }

  public void deleteAnnouncement(long id) {
    announcementMapper.delete(id);
  }

  @Transactional
  public int deleteAnnouncements(List<Long> ids) {
    if (ids == null || ids.isEmpty()) {
      return 0;
    }
    int count = 0;
    for (Long id : ids) {
      if (id != null) {
        count += announcementMapper.delete(id);
      }
    }
    return count;
  }

  public int pushAnnouncement(long id, List<String> targets, List<Long> groupIds) {
    AnnouncementRow row = announcementMapper.findById(id);
    if (row == null) {
      throw new IllegalArgumentException("公告不存在");
    }
    return broadcast(id, row, targets, groupIds);
  }

  /**
   * 批量推送多条公告到指定邮箱/分组/全部。每条公告各群发一次（收件人各自去重），
   * 返回本次推送的公告条数与实际收件人数。
   */
  @Transactional
  public Map<String, Object> pushAnnouncementsBatch(List<Long> ids, List<String> targets, List<Long> groupIds) {
    if (ids == null || ids.isEmpty()) {
      throw new IllegalArgumentException("请先选择要推送的公告");
    }
    // 先算一次收件人数用于回显（各条公告收件范围一致）
    int recipients = broadcastService.resolveRecipients(targets, groupIds).size();
    if (recipients == 0) {
      throw new IllegalArgumentException("没有可推送的订阅邮箱：请确认已有「已订阅」用户，或所选邮箱/分组仍处于已订阅状态");
    }
    int pushed = 0;
    for (Long id : ids) {
      if (id == null) {
        continue;
      }
      AnnouncementRow row = announcementMapper.findById(id);
      if (row == null) {
        continue;
      }
      broadcast(id, row, targets, groupIds);
      pushed++;
    }
    return Map.of("announcements", pushed, "recipients", recipients);
  }

  private int broadcast(long id, AnnouncementRow row, List<String> targets, List<Long> groupIds) {
    String subject = "【JokerDeck】" + safeText(row.category()) + "：" + safeText(row.title());
    String html = buildAnnouncementHtml(row);
    int count = broadcastService.send(targets, groupIds, subject, html);
    if (count > 0) {
      announcementMapper.recordPush(id, count);
    }
    return count;
  }

  @Scheduled(cron = "0 * * * * *")
  public void expireAnnouncements() {
    announcementMapper.expireOverdue();
  }

  private static String normalizeAnnouncementStatus(String status, String fallback) {
    if ("草稿".equals(status)) {
      return "草稿";
    }
    if ("已失效".equals(status)) {
      return "已失效";
    }
    if ("有效".equals(status)) {
      return "有效";
    }
    return fallback == null || fallback.isBlank() ? "有效" : fallback;
  }

  private static String emptyToNull(String value) {
    return value == null || value.trim().isEmpty() ? null : value.trim();
  }

  private static String safeText(String value) {
    return value == null ? "" : value;
  }

  private static String buildAnnouncementHtml(AnnouncementRow row) {
    String title = escapeHtml(row.title());
    String category = escapeHtml(row.category());
    String createdAt = escapeHtml(row.createdAt());
    String expiresAt = row.expiresAt() == null ? "长期有效" : escapeHtml(row.expiresAt());
    return "<div style=\"max-width:640px;margin:0 auto;font-family:-apple-system,Segoe UI,Microsoft YaHei,sans-serif;color:#1f2937;\">"
        + "<div style=\"padding:20px 24px;background:linear-gradient(135deg,#3b82f6,#8b5cf6);border-radius:12px 12px 0 0;\">"
        + "<div style=\"font-size:12px;color:rgba(255,255,255,.86);letter-spacing:.08em;\">JokerDeck · " + category + "</div>"
        + "<div style=\"font-size:20px;font-weight:700;color:#fff;margin-top:8px;\">" + title + "</div>"
        + "</div>"
        + "<div style=\"padding:24px;border:1px solid #e5e7eb;border-top:0;border-radius:0 0 12px 12px;font-size:15px;line-height:1.8;background:#fff;\">"
        + row.content()
        + "<div style=\"margin-top:20px;padding-top:16px;border-top:1px solid #eef2f7;font-size:12px;color:#6b7280;display:flex;justify-content:space-between;gap:12px;flex-wrap:wrap;\">"
        + "<span>发布时间：" + createdAt + "</span>"
        + "<span>状态：" + escapeHtml(row.status()) + "</span>"
        + "<span>失效时间：" + expiresAt + "</span>"
        + "</div>"
        + "</div></div>";
  }

  private static String escapeHtml(String value) {
    if (value == null) {
      return "";
    }
    return value
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;");
  }
}
