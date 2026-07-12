package com.example.codexedu.service;

import com.example.codexedu.entity.MailSettingRow;
import com.example.codexedu.mapper.MailSettingMapper;
import jakarta.mail.internet.MimeMessage;
import java.util.List;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

/**
 * 邮件发送服务。SMTP 配置由后台「邮件设置」页面维护，存于 mail_settings 表，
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
        && s.username() != null && !s.username().isBlank();
  }

  private JavaMailSenderImpl buildSender(MailSettingRow s) {
    JavaMailSenderImpl sender = new JavaMailSenderImpl();
    sender.setHost(s.host());
    sender.setPort(s.port());
    sender.setUsername(s.username());
    sender.setPassword(s.password());
    sender.setDefaultEncoding("UTF-8");
    Properties props = sender.getJavaMailProperties();
    props.put("mail.transport.protocol", "smtp");
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.connectiontimeout", "10000");
    props.put("mail.smtp.timeout", "10000");
    props.put("mail.smtp.writetimeout", "10000");
    if (s.sslEnable()) {
      props.put("mail.smtp.ssl.enable", "true");
    } else {
      props.put("mail.smtp.starttls.enable", "true");
    }
    return sender;
  }

  public void send(String to, String subject, String body) {
    MailSettingRow s = mailSettingMapper.find();
    if (s == null || !s.enabled() || s.host() == null || s.host().isBlank()
        || s.username() == null || s.username().isBlank()) {
      return;
    }
    JavaMailSenderImpl sender = buildSender(s);
    SimpleMailMessage message = new SimpleMailMessage();
    String fromName = (s.fromName() == null || s.fromName().isBlank()) ? "JokerDeck" : s.fromName();
    message.setFrom(fromName + " <" + s.username() + ">");
    message.setTo(to);
    message.setSubject(subject);
    message.setText(body);
    try {
      sender.send(message);
      log.info("邮件已发送: to={}, subject={}", to, subject);
    } catch (Exception e) {
      log.error("邮件发送失败: to={}, host={}, port={}, 原因={}", to, s.host(), s.port(), rootMessage(e), e);
      throw new IllegalStateException("邮件发送失败：" + rootMessage(e), e);
    }
  }

  /** 发送测试邮件；失败时抛出异常，供后台展示错误原因。 */
  public void sendTest(String to) {
    MailSettingRow s = mailSettingMapper.find();
    if (s == null || s.host() == null || s.host().isBlank() || s.username() == null || s.username().isBlank()) {
      throw new IllegalArgumentException("请先填写并保存 SMTP 服务器和发件邮箱");
    }
    JavaMailSenderImpl sender = buildSender(s);
    SimpleMailMessage message = new SimpleMailMessage();
    String fromName = (s.fromName() == null || s.fromName().isBlank()) ? "JokerDeck" : s.fromName();
    message.setFrom(fromName + " <" + s.username() + ">");
    message.setTo(to);
    message.setSubject("【JokerDeck】邮件配置测试");
    message.setText("这是一封测试邮件，收到即表示 SMTP 配置成功。");
    try {
      sender.send(message);
      log.info("测试邮件已提交给 SMTP: to={}, host={}, port={}, from={}", to, s.host(), s.port(), s.username());
    } catch (Exception e) {
      log.error("测试邮件发送失败: to={}, host={}, port={}, ssl={}, 原因={}",
          to, s.host(), s.port(), s.sslEnable(), rootMessage(e), e);
      throw new IllegalArgumentException("发送失败：" + rootMessage(e));
    }
  }

  public void broadcast(List<String> recipients, String subject, String body) {
    if (!isEnabled()) {
      return;
    }
    for (String to : recipients) {
      try {
        send(to, subject, body);
      } catch (Exception ignored) {
        // 单个收件人失败不影响其他人
      }
    }
  }

  /** 发送 HTML 邮件（公告正文为富文本时使用）。 */
  public void sendHtml(String to, String subject, String html) {
    MailSettingRow s = mailSettingMapper.find();
    if (s == null || !s.enabled() || s.host() == null || s.host().isBlank()
        || s.username() == null || s.username().isBlank()) {
      return;
    }
    JavaMailSenderImpl sender = buildSender(s);
    String fromName = (s.fromName() == null || s.fromName().isBlank()) ? "JokerDeck" : s.fromName();
    try {
      MimeMessage message = sender.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
      helper.setFrom(s.username(), fromName);
      helper.setTo(to);
      helper.setSubject(subject);
      helper.setText(html, true);
      sender.send(message);
    } catch (Exception e) {
      throw new IllegalStateException(rootMessage(e), e);
    }
  }

  /** 异步群发，避免阻塞发布/推送接口（SMTP 慢时不影响响应）。 */
  @Async
  public void broadcastHtml(List<String> recipients, String subject, String html) {
    if (!isEnabled()) {
      return;
    }
    for (String to : recipients) {
      try {
        sendHtml(to, subject, html);
      } catch (Exception ignored) {
        // 单个收件人失败不影响其他人
      }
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
