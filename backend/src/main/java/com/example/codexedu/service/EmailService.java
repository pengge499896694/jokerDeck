package com.example.codexedu.service;

import com.example.codexedu.entity.MailSettingRow;
import com.example.codexedu.mapper.MailSettingMapper;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * 邮件发送服务。SMTP 配置由后台“邮件设置”页面维护，存于 mail_settings 表，
 * 每次发送时按当前配置动态构建 JavaMailSender，改配置无需重启。
 */
@Service
public class EmailService {
  private static final Logger log = LoggerFactory.getLogger(EmailService.class);
  private final MailSettingMapper mailSettingMapper;

  public EmailService(MailSettingMapper mailSettingMapper) {
    this.mailSettingMapper = mailSettingMapper;
  }

  public MailSettingRow settings() {
    return mailSettingMapper.find();
  }

  public boolean isEnabled() {
    MailSettingRow s = mailSettingMapper.find();
    return s != null && s.enabled()
        && s.host() != null && !s.host().isBlank()
        && s.username() != null && !s.username().isBlank()
        && s.password() != null && !s.password().isBlank();
  }

  public void requireEnabled() {
    if (!isEnabled()) {
      throw new IllegalArgumentException("邮件服务尚未开启或 SMTP 配置不完整，请先到后台「邮件设置」开启并填写服务器/邮箱/授权码");
    }
  }

  private JavaMailSenderImpl buildSender(MailSettingRow s) {
    JavaMailSenderImpl sender = new JavaMailSenderImpl();
    sender.setHost(s.host());
    sender.setPort(s.port() <= 0 ? 465 : s.port());
    sender.setUsername(s.username());
    sender.setPassword(s.password());
    sender.setDefaultEncoding("UTF-8");
    Properties props = sender.getJavaMailProperties();
    props.put("mail.transport.protocol", "smtp");
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.connectiontimeout", "15000");
    props.put("mail.smtp.timeout", "20000");
    props.put("mail.smtp.writetimeout", "20000");
    if (s.sslEnable()) {
      props.put("mail.smtp.ssl.enable", "true");
      props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
      props.put("mail.smtp.socketFactory.port", String.valueOf(s.port() <= 0 ? 465 : s.port()));
      props.put("mail.smtp.ssl.trust", s.host());
    } else {
      props.put("mail.smtp.starttls.enable", "true");
      props.put("mail.smtp.starttls.required", "true");
    }
    return sender;
  }

  private static String fromName(MailSettingRow s) {
    return (s.fromName() == null || s.fromName().isBlank()) ? "JokerDeck" : s.fromName().trim();
  }

  public void send(String to, String subject, String body) {
    requireEnabled();
    MailSettingRow s = mailSettingMapper.find();
    JavaMailSenderImpl sender = buildSender(s);
    try {
      MimeMessage message = sender.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
      helper.setFrom(new InternetAddress(s.username(), fromName(s), "UTF-8"));
      helper.setTo(to);
      helper.setSubject(subject);
      helper.setText(body, false);
      sender.send(message);
      log.info("邮件已发送 to={}, subject={}", to, subject);
    } catch (Exception e) {
      log.error("邮件发送失败 to={}, host={}, port={}, 原因={}", to, s.host(), s.port(), rootMessage(e), e);
      throw new IllegalStateException("邮件发送失败：" + rootMessage(e), e);
    }
  }

  /** 发送测试邮件；失败时抛出异常，供后台展示错误原因。 */
  public void sendTest(String to) {
    MailSettingRow s = mailSettingMapper.find();
    if (s == null || s.host() == null || s.host().isBlank() || s.username() == null || s.username().isBlank()) {
      throw new IllegalArgumentException("请先填写并保存 SMTP 服务器和发件邮箱");
    }
    if (s.password() == null || s.password().isBlank()) {
      throw new IllegalArgumentException("请先填写并保存邮箱授权码/密码");
    }
    JavaMailSenderImpl sender = buildSender(s);
    try {
      MimeMessage message = sender.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
      helper.setFrom(new InternetAddress(s.username(), fromName(s), "UTF-8"));
      helper.setTo(to);
      helper.setSubject("【JokerDeck】邮件配置测试");
      helper.setText("这是一封测试邮件，收到即表示 SMTP 配置成功。", false);
      sender.send(message);
      log.info("测试邮件已提交给 SMTP: to={}, host={}, port={}, from={}", to, s.host(), s.port(), s.username());
    } catch (Exception e) {
      log.error("测试邮件发送失败 to={}, host={}, port={}, ssl={}, 原因={}",
          to, s.host(), s.port(), s.sslEnable(), rootMessage(e), e);
      throw new IllegalArgumentException("发送失败：" + rootMessage(e));
    }
  }

  public void broadcast(List<String> recipients, String subject, String body) {
    requireEnabled();
    for (String to : recipients) {
      try {
        send(to, subject, body);
      } catch (Exception e) {
        log.warn("群发文本邮件失败 to={}, 原因={}", to, rootMessage(e));
      }
    }
  }

  /** 发送 HTML 邮件（公告正文为富文本时使用）。 */
  public void sendHtml(String to, String subject, String html) {
    requireEnabled();
    MailSettingRow s = mailSettingMapper.find();
    JavaMailSenderImpl sender = buildSender(s);
    try {
      MimeMessage message = sender.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
      helper.setFrom(new InternetAddress(s.username(), fromName(s), "UTF-8"));
      helper.setTo(to);
      helper.setSubject(subject);
      helper.setText(html, true);
      sender.send(message);
      log.info("HTML 邮件已发送 to={}, subject={}", to, subject);
    } catch (Exception e) {
      log.error("HTML 邮件发送失败 to={}, host={}, port={}, 原因={}", to, s.host(), s.port(), rootMessage(e), e);
      throw new IllegalStateException("邮件发送失败：" + rootMessage(e), e);
    }
  }

  /**
   * 同步群发 HTML，返回实际发送成功的人数。
   * 用于“发布并推送 / 手动推送”，避免异步吞异常导致前台显示已推送但对方收不到。
   *
   * 关键：整批复用同一个 SMTP 连接，只登录一次。若每封都新建连接重新登录，
   * QQ/163 等会因“短时间登录过于频繁”返回 535 login frequency limited 导致群发失败。
   * 收件人之间再加小间隔进一步降低被限频概率。
   */
  public int broadcastHtmlSync(List<String> recipients, String subject, String html) {
    requireEnabled();
    if (recipients == null || recipients.isEmpty()) {
      return 0;
    }
    MailSettingRow s = mailSettingMapper.find();
    JavaMailSenderImpl sender = buildSender(s);
    int ok = 0;
    List<String> failed = new ArrayList<>();
    Transport transport = null;
    try {
      Session session = sender.getSession();
      transport = session.getTransport("smtp");
      // 只登录一次，后续所有邮件复用此连接
      transport.connect(sender.getHost(), sender.getPort(), sender.getUsername(), sender.getPassword());
      boolean first = true;
      for (String to : recipients) {
        try {
          if (!first) {
            try { Thread.sleep(300); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
          }
          first = false;
          MimeMessage message = sender.createMimeMessage();
          MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
          helper.setFrom(new InternetAddress(s.username(), fromName(s), "UTF-8"));
          helper.setTo(to);
          helper.setSubject(subject);
          helper.setText(html, true);
          message.saveChanges();
          transport.sendMessage(message, message.getAllRecipients());
          ok++;
          log.info("HTML 邮件已发送 to={}, subject={}", to, subject);
        } catch (Exception e) {
          failed.add(to + "(" + rootMessage(e) + ")");
          log.warn("群发 HTML 失败 to={}, 原因={}", to, rootMessage(e));
        }
      }
    } catch (Exception e) {
      // 连接/登录阶段就失败：整批发不出去
      log.error("群发建立 SMTP 连接失败 host={}, port={}, 原因={}", s.host(), s.port(), rootMessage(e), e);
      throw new IllegalStateException("邮件发送失败：" + rootMessage(e), e);
    } finally {
      if (transport != null) {
        try { transport.close(); } catch (Exception ignored) { /* 忽略关闭异常 */ }
      }
    }
    if (ok == 0) {
      String detail = failed.isEmpty() ? "SMTP 发送失败" : String.join("; ", failed.subList(0, Math.min(3, failed.size())));
      throw new IllegalStateException("邮件全部发送失败：" + detail);
    }
    if (!failed.isEmpty()) {
      log.warn("群发部分失败 success={}, failed={}, samples={}", ok, failed.size(), failed.subList(0, Math.min(3, failed.size())));
    }
    return ok;
  }

  /** 异步群发，避免阻塞发布接口（SMTP 慢时不影响响应）。 */
  @Async
  public void broadcastHtml(List<String> recipients, String subject, String html) {
    try {
      broadcastHtmlSync(recipients, subject, html);
    } catch (Exception e) {
      log.error("异步群发失败 subject={}, 原因={}", subject, rootMessage(e), e);
    }
  }

  private static String rootMessage(Throwable e) {
    Throwable t = e;
    while (t.getCause() != null && t.getCause() != t) {
      t = t.getCause();
    }
    return t.getMessage() == null ? e.toString() : t.getMessage();
  }
}
