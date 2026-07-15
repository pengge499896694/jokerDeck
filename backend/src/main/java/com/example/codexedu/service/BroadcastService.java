package com.example.codexedu.service;

import com.example.codexedu.mapper.SubscriberGroupMapper;
import com.example.codexedu.mapper.SubscriberMapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;

/**
 * 统一的推送收件人解析与群发。公告、文档共用。
 * 推送范围三选一：指定邮箱 / 指定分组 / 全部已订阅；结果始终去重；
 * 同一人即使在多个分组，同一条内容也只收到一封。
 */
@Service
public class BroadcastService {
  private final SubscriberMapper subscriberMapper;
  private final SubscriberGroupMapper groupMapper;
  private final EmailService emailService;

  public BroadcastService(SubscriberMapper subscriberMapper, SubscriberGroupMapper groupMapper,
                          EmailService emailService) {
    this.subscriberMapper = subscriberMapper;
    this.groupMapper = groupMapper;
    this.emailService = emailService;
  }

  /**
   * 解析收件人并同步群发一次。返回实际发送成功人数。
   * @param emails   指定邮箱（可空）
   * @param groupIds 指定分组（可空）
   * 二者都为空时推送给全部已订阅邮箱。
   */
  public int send(List<String> emails, List<Long> groupIds, String subject, String html) {
    emailService.requireEnabled();
    List<String> recipients = resolveRecipients(emails, groupIds);
    if (recipients.isEmpty()) {
      throw new IllegalArgumentException("没有可推送的订阅邮箱：请确认已有「已订阅」用户，或所选邮箱仍处于已订阅状态");
    }
    return emailService.broadcastHtmlSync(recipients, subject, html);
  }

  /** 只解析收件人（去重后），不发送 —— 供预览人数用。 */
  public List<String> resolveRecipients(List<String> emails, List<Long> groupIds) {
    Set<String> result = new LinkedHashSet<>();
    if (groupIds != null && !groupIds.isEmpty()) {
      for (String e : groupMapper.findActiveEmailsByGroups(groupIds)) {
        addNormalized(result, e);
      }
    } else if (emails != null && !emails.isEmpty()) {
      Set<String> active = new HashSet<>();
      for (String e : subscriberMapper.findActiveEmails()) addNormalized(active, e);
      Set<String> picked = new LinkedHashSet<>();
      for (String e : emails) addNormalized(picked, e);
      for (String e : picked) {
        if (active.contains(e)) result.add(e);
      }
    } else {
      for (String e : subscriberMapper.findActiveEmails()) addNormalized(result, e);
    }
    return new ArrayList<>(result);
  }

  private static void addNormalized(Set<String> set, String email) {
    if (email != null && !email.isBlank()) set.add(email.trim().toLowerCase());
  }
}
