package com.example.codexedu.service;

import com.example.codexedu.entity.*;
import com.example.codexedu.mapper.*;
import java.util.List;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {
  // 允许的邮箱后缀：126 / 163 / qq / gmail / outlook / foxmail
  private static final Pattern EMAIL_PATTERN =
      Pattern.compile("^[A-Za-z0-9._%+-]+@(126|163|qq|foxmail|gmail|outlook|hotmail)\\.(com|cn)$", Pattern.CASE_INSENSITIVE);

  private final AnnouncementMapper announcementMapper;
  private final SubscriberMapper subscriberMapper;
  private final EmailCodeMapper emailCodeMapper;
  private final MailSettingMapper mailSettingMapper;
  private final EmailService emailService;

  public NotificationService(AnnouncementMapper announcementMapper, SubscriberMapper subscriberMapper,
                             EmailCodeMapper emailCodeMapper, MailSettingMapper mailSettingMapper,
                             EmailService emailService) {
    this.announcementMapper = announcementMapper;
    this.subscriberMapper = subscriberMapper;
    this.emailCodeMapper = emailCodeMapper;
    this.mailSettingMapper = mailSettingMapper;
    this.emailService = emailService;
  }

  private static boolean isValidEmail(String email) {
    return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
  }

  // ===================== 前台：公告浏览 =====================

  public List<AnnouncementRow> publicAnnouncements() {
    announcementMapper.expireOverdue();
    return announcementMapper.findActive();
  }

  // ===================== 前台：验证码 + 订阅 =====================

  /** 查询邮箱订阅状态：已订阅 / 已退订 / 已拉黑 / 未订阅（供前台订阅前校验）。 */
  public String subscriptionStatus(String email) {
    if (!isValidEmail(email)) {
      throw new IllegalArgumentException("请填写合法的邮箱地址（支持 126/163/qq/gmail 等）");
    }
    String status = subscriberMapper.findStatusByEmail(email.trim().toLowerCase());
    return status == null ? "未订阅" : status;
  }

  public void sendCode(String email) {
    if (!isValidEmail(email)) {
      throw new IllegalArgumentException("请填写合法的邮箱地址（支持 126/163/qq/gmail 等）");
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
    // 先发信，成功后再入库，避免发送失败却锁死 60 秒重试
    emailService.send(normalized, "【JokerDeck】订阅验证码",
        "您的订阅验证码是：" + code + "，10 分钟内有效。若非本人操作请忽略。");
    emailCodeMapper.insert(normalized, code);
  }

  private String generateCode(String seed) {
    // 避免使用 Math.random（在部分环境受限），用 seed + 纳秒派生 6 位数字
    long base = Math.abs((seed + System.nanoTime()).hashCode());
    int num = (int) (base % 1000000);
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
    // 确认邮件只是通知，发送失败不应回滚订阅
    if (emailService.isEnabled()) {
      try {
        emailService.send(normalized, "【JokerDeck】订阅成功",
            "您已成功订阅羊毛福利与配置更新推送，后续有新动态会第一时间通知您。");
      } catch (Exception ignored) {
        // 已订阅成功，确认邮件失败可忽略
      }
    }
  }

  public void unsubscribe(String email) {
    if (email != null) {
      subscriberMapper.unsubscribe(email.trim().toLowerCase());
    }
  }

  /** 后台管理员手动添加订阅者，跳过验证码，但仍校验邮箱格式。 */
  public void addSubscriberByAdmin(String email) {
    if (!isValidEmail(email)) {
      throw new IllegalArgumentException("请填写合法的邮箱地址（支持 126/163/qq/gmail 等）");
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

  // ===================== 后台：订阅者 =====================

  public List<SubscriberRow> subscribers() {
    return subscriberMapper.findAll();
  }

  public void deleteSubscriber(long id) {
    subscriberMapper.delete(id);
  }

  /** 更新订阅者状态：已订阅 / 已退订 / 已拉黑。 */
  public void updateSubscriberStatus(long id, String status) {
    if (!"已订阅".equals(status) && !"已退订".equals(status) && !"已拉黑".equals(status)) {
      throw new IllegalArgumentException("非法的订阅状态");
    }
    subscriberMapper.updateStatus(id, status);
  }

  // ===================== 后台：邮件设置 =====================

  private static final String PWD_MASK = "******";

  /** 读取配置，密码用占位符遮掩，不回传明文。 */
  public MailSettingRow mailSettings() {
    MailSettingRow s = emailService.settings();
    if (s == null) return null;
    String masked = (s.password() == null || s.password().isEmpty()) ? "" : PWD_MASK;
    return new MailSettingRow(s.id(), s.enabled(), s.host(), s.port(),
        s.username(), masked, s.sslEnable(), s.fromName(), s.updatedAt());
  }

  /** 保存配置；密码为空或为占位符时保留原密码，不覆盖。 */
  public MailSettingRow saveMailSettings(SaveMailSettingRequest req) {
    MailSettingRow current = emailService.settings();
    String password = req.password();
    if (password == null || password.isEmpty() || PWD_MASK.equals(password)) {
      password = current == null ? "" : current.password();
    }
    int port = (req.port() == null || req.port() <= 0) ? 465 : req.port();
    String host = (req.host() == null || req.host().isBlank()) ? "smtp.qq.com" : req.host().trim();
    String fromName = (req.fromName() == null || req.fromName().isBlank()) ? "JokerDeck" : req.fromName().trim();
    mailSettingMapper.update(req.enabled(), host, port,
        req.username() == null ? "" : req.username().trim(), password, req.sslEnable(), fromName);
    return mailSettings();
  }

  public void sendTestMail(String to) {
    if (!isValidEmail(to)) {
      throw new IllegalArgumentException("请填写合法的测试收件邮箱");
    }
    emailService.sendTest(to.trim().toLowerCase());
  }

  // ===================== 后台：公告管理 =====================

  public List<AnnouncementRow> announcements() {
    announcementMapper.expireOverdue();
    return announcementMapper.findAll();
  }

  /** 按 id 取单条公告（含完整正文，供编辑时加载）。 */
  public AnnouncementRow announcement(long id) {
    AnnouncementRow row = announcementMapper.findById(id);
    if (row == null) throw new IllegalArgumentException("公告不存在");
    return row;
  }

  @Transactional
  public AnnouncementRow createAnnouncement(SaveAnnouncementRequest req) {
    String status = (req.status() == null || req.status().isEmpty()) ? "有效" : req.status();
    announcementMapper.insert(req.title(), req.category(), req.content(), status,
        emptyToNull(req.expiresAt()), req.createdBy() == null ? "" : req.createdBy());
    long id = announcementMapper.lastInsertId();
    AnnouncementRow row = announcementMapper.findById(id);
    // 新建且有效时，向订阅者广播一次并记录推送
    if ("有效".equals(status)) {
      broadcast(id, row, null);
    }
    return announcementMapper.findById(id);
  }

  @Transactional
  public AnnouncementRow updateAnnouncement(long id, SaveAnnouncementRequest req) {
    AnnouncementRow existing = announcementMapper.findById(id);
    if (existing == null) throw new IllegalArgumentException("公告不存在");
    String status = (req.status() == null || req.status().isEmpty()) ? existing.status() : req.status();
    announcementMapper.update(id, req.title(), req.category(), req.content(), status, emptyToNull(req.expiresAt()));
    return announcementMapper.findById(id);
  }

  public AnnouncementRow updateStatus(long id, String status) {
    announcementMapper.updateStatus(id, status);
    return announcementMapper.findById(id);
  }

  public void deleteAnnouncement(long id) {
    announcementMapper.delete(id);
  }

  // 手动向订阅者推送某条公告。targets 为空则推送给全部已订阅邮箱；
  // 否则只推送给 targets 中且仍处于「已订阅」状态的邮箱。
  public int pushAnnouncement(long id, List<String> targets) {
    AnnouncementRow row = announcementMapper.findById(id);
    if (row == null) throw new IllegalArgumentException("公告不存在");
    return broadcast(id, row, targets);
  }

  // 计算收件人（去重）并群发一次，每人只收到一封；随后记录推送次数/时间/人数。
  private int broadcast(long id, AnnouncementRow row, List<String> targets) {
    // 用 LinkedHashSet 去重，防止同一邮箱重复收到
    java.util.Set<String> emails = new java.util.LinkedHashSet<>();
    for (String e : subscriberMapper.findActiveEmails()) {
      if (e != null && !e.isBlank()) emails.add(e.trim().toLowerCase());
    }
    if (targets != null && !targets.isEmpty()) {
      java.util.Set<String> picked = new java.util.HashSet<>();
      for (String t : targets) {
        if (t != null) picked.add(t.trim().toLowerCase());
      }
      emails.retainAll(picked);
    }
    if (emails.isEmpty() || !emailService.isEnabled()) {
      return 0;
    }
    String subject = "【JokerDeck】" + row.category() + "：" + row.title();
    String html = buildAnnouncementHtml(row);
    List<String> recipients = new java.util.ArrayList<>(emails);
    emailService.broadcastHtml(recipients, subject, html);
    // 记录本次推送（收件人已去重，人数准确）
    announcementMapper.recordPush(id, recipients.size());
    return recipients.size();
  }

  private static String emptyToNull(String s) {
    return (s == null || s.trim().isEmpty()) ? null : s.trim();
  }

  // 将公告正文（富文本 HTML）包成一封带样式的邮件
  private static String buildAnnouncementHtml(AnnouncementRow row) {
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
