package com.example.codexedu.service;

import com.example.codexedu.entity.SaveWoolTokenRequest;
import com.example.codexedu.entity.WoolTokenPublicRow;
import com.example.codexedu.entity.WoolTokenRow;
import com.example.codexedu.mapper.WoolTokenMapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/** 羊毛可用 token 分享。含真实 apikey，前台展示遮掩后的预览。 */
@Service
public class WoolTokenService {
  private final WoolTokenMapper mapper;
  private final BroadcastService broadcastService;

  public WoolTokenService(WoolTokenMapper mapper, BroadcastService broadcastService) {
    this.mapper = mapper;
    this.broadcastService = broadcastService;
  }

  public List<WoolTokenPublicRow> publicTokens() {
    expireOverdueTokens();
    List<WoolTokenPublicRow> result = new ArrayList<>();
    for (WoolTokenRow token : mapper.findActivePublic()) {
      result.add(new WoolTokenPublicRow(
          token.id(),
          token.name(),
          token.category(),
          token.groupName(),
          maskToken(token.tokenValue()),
          token.baseUrl(),
          token.note(),
          token.availableModels(),
          token.modelImage(),
          token.totalQuota(),
          token.remainingQuota(),
          token.status(),
          token.expiresAt()));
    }
    return result;
  }

  public List<WoolTokenRow> tokens() {
    expireOverdueTokens();
    return mapper.findAllDetail();
  }

  /**
   * 前台「一键导入 CC Switch」按需取真实 token：仅对「可用」且未失效的 token 返回明文，
   * 供用户点击时即时拉取；列表接口仍只给脱敏预览，避免整表明文被爬取。
   */
  public Map<String, String> ccSwitchPayload(long id) {
    expireOverdueTokens();
    WoolTokenRow token = mapper.findById(id);
    if (token == null) {
      throw new IllegalArgumentException("Token 不存在");
    }
    if (!"可用".equals(token.status())) {
      throw new IllegalArgumentException("该 Token 当前不可用，无法导入");
    }
    if (token.tokenValue() == null || token.tokenValue().isBlank()) {
      throw new IllegalArgumentException("该 Token 未配置 api key，无法导入");
    }
    Map<String, String> payload = new LinkedHashMap<>();
    payload.put("name", token.name());
    payload.put("provider", safe(token.category(), "CCSwitch"));
    payload.put("group", safe(token.groupName(), "Claude Code"));
    payload.put("apiKey", token.tokenValue());
    payload.put("baseUrl", safe(token.baseUrl(), ""));
    payload.put("note", safe(token.note(), ""));
    return payload;
  }

  public WoolTokenRow token(long id) {
    expireOverdueTokens();
    WoolTokenRow row = mapper.findById(id);
    if (row == null) {
      throw new IllegalArgumentException("Token 不存在");
    }
    return row;
  }

  public WoolTokenRow createToken(SaveWoolTokenRequest request) {
    String status = normalizeStatus(request.status());
    mapper.insert(
        request.name().trim(),
        safe(request.category(), "其他"),
        normalizeGroup(request.groupName()),
        safe(request.tokenValue(), ""),
        safe(request.baseUrl(), ""),
        safe(request.note(), ""),
        safe(request.availableModels(), ""),
        emptyToNull(request.modelImage()),
        safe(request.totalQuota(), ""),
        safe(request.remainingQuota(), ""),
        status,
        emptyToNull(request.expiresAt()),
        request.sortOrder() == null ? 0 : request.sortOrder());
    return mapper.findById(mapper.lastInsertId());
  }

  public WoolTokenRow updateToken(long id, SaveWoolTokenRequest request) {
    WoolTokenRow existing = mapper.findById(id);
    if (existing == null) {
      throw new IllegalArgumentException("Token 不存在");
    }
    String status = normalizeStatus(request.status());
    mapper.update(
        id,
        request.name().trim(),
        safe(request.category(), "其他"),
        normalizeGroup(request.groupName()),
        safe(request.tokenValue(), ""),
        safe(request.baseUrl(), ""),
        safe(request.note(), ""),
        safe(request.availableModels(), ""),
        emptyToNull(request.modelImage()),
        safe(request.totalQuota(), ""),
        safe(request.remainingQuota(), ""),
        status,
        emptyToNull(request.expiresAt()),
        request.sortOrder() == null ? existing.sortOrder() : request.sortOrder());
    return mapper.findById(id);
  }

  public WoolTokenRow updateStatus(long id, String status) {
    mapper.updateStatus(id, normalizeStatus(status));
    return mapper.findById(id);
  }

  /**
   * 修改 token 额度后按需推送通知：给指定邮箱 / 分组（都为空则全部已订阅）群发一封额度更新邮件。
   * 邮件只展示脱敏后的 token 预览，不外泄真实明文。返回实际发送人数。
   */
  public int pushQuotaUpdate(long id, List<String> emails, List<Long> groupIds) {
    WoolTokenRow token = mapper.findById(id);
    if (token == null) {
      throw new IllegalArgumentException("Token 不存在");
    }
    String subject = "【JokerDeck】羊毛额度更新：" + safe(token.name(), "Token");
    String html = buildQuotaHtml(token);
    return broadcastService.send(emails, groupIds, subject, html);
  }

  private static String buildQuotaHtml(WoolTokenRow token) {
    String name = escapeHtml(safe(token.name(), "Token"));
    String group = escapeHtml(safe(token.groupName(), "Claude Code"));
    String total = escapeHtml(safe(token.totalQuota(), "未标注"));
    String remaining = escapeHtml(safe(token.remainingQuota(), "未标注"));
    String baseUrl = escapeHtml(safe(token.baseUrl(), "—"));
    String status = escapeHtml(safe(token.status(), "可用"));
    String note = token.note() == null || token.note().isBlank() ? "" :
        "<div style=\"margin-top:12px;font-size:13px;color:#6b7280;\">备注：" + escapeHtml(token.note()) + "</div>";
    return "<div style=\"max-width:640px;margin:0 auto;font-family:-apple-system,Segoe UI,Microsoft YaHei,sans-serif;color:#1f2937;\">"
        + "<div style=\"padding:20px 24px;background:linear-gradient(135deg,#10b981,#3b82f6);border-radius:12px 12px 0 0;\">"
        + "<div style=\"font-size:12px;color:rgba(255,255,255,.86);letter-spacing:.08em;\">JokerDeck · 羊毛额度更新</div>"
        + "<div style=\"font-size:20px;font-weight:700;color:#fff;margin-top:8px;\">" + name + "</div>"
        + "</div>"
        + "<div style=\"padding:24px;border:1px solid #e5e7eb;border-top:0;border-radius:0 0 12px 12px;font-size:15px;line-height:1.9;background:#fff;\">"
        + "<div>分组：<strong>" + group + "</strong></div>"
        + "<div>剩余额度：<strong style=\"color:#10b981;\">" + remaining + "</strong> / 总额度：" + total + "</div>"
        + "<div>状态：" + status + "</div>"
        + "<div>API 地址：" + baseUrl + "</div>"
        + note
        + "<div style=\"margin-top:16px;font-size:13px;color:#6b7280;\">前往站点查看并一键导入使用。</div>"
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

  public void deleteToken(long id) {
    mapper.delete(id);
  }

  @Scheduled(cron = "0 * * * * *")
  public void expireOverdueTokens() {
    mapper.expireOverdue();
  }

  public WoolTokenRow importCcSwitch(String payload) {
    Map<String, String> parsed = parseCcSwitchPayload(payload);
    String tokenValue = parsed.getOrDefault("tokenValue", "");
    if (tokenValue.isBlank()) {
      throw new IllegalArgumentException("未从导入内容中识别到 token / api key");
    }

    String provider = parsed.getOrDefault("provider", "CCSwitch");
    String baseUrl = parsed.getOrDefault("baseUrl", "");
    String category = parsed.getOrDefault("category", "CCSwitch");
    String note = parsed.getOrDefault("note", "通过 CC Switch 一键导入");
    String displayName = parsed.getOrDefault("name", provider + " 导入");

    mapper.insert(displayName, category, "Claude Code", tokenValue, baseUrl, note, "", null, "", "", "可用", null, 0);
    return mapper.findById(mapper.lastInsertId());
  }

  private static Map<String, String> parseCcSwitchPayload(String payload) {
    String text = payload == null ? "" : payload.trim();
    if (text.isBlank()) {
      throw new IllegalArgumentException("导入内容不能为空");
    }

    Map<String, String> values = new LinkedHashMap<>();
    String[] lines = text.split("\\r?\\n");
    for (String rawLine : lines) {
      String line = rawLine.trim();
      if (line.isEmpty() || line.startsWith("#") || line.startsWith("//")) {
        continue;
      }
      if (line.startsWith("{") || line.startsWith("[")) {
        collectJsonLikeValues(text, values);
        break;
      }

      int separator = line.indexOf('=');
      if (separator < 0) {
        separator = line.indexOf(':');
      }
      if (separator > 0) {
        String key = line.substring(0, separator).trim().replace("\"", "").replace("'", "");
        String value = line.substring(separator + 1).trim();
        values.put(key, trimWrapping(value));
      } else if (line.startsWith("http://") || line.startsWith("https://")) {
        values.put("baseUrl", line);
      } else if (!values.containsKey("tokenValue")) {
        values.put("tokenValue", trimWrapping(line));
      }
    }

    String tokenValue = firstNonBlank(values,
        "tokenValue", "token", "apiKey", "apikey", "key", "sk", "accessToken", "authToken");
    String baseUrl = firstNonBlank(values,
        "baseUrl", "base_url", "apiBase", "api_base", "endpoint", "url", "host");
    String provider = firstNonBlank(values,
        "provider", "providerName", "name", "modelProvider", "channel", "platform");

    Map<String, String> parsed = new LinkedHashMap<>();
    parsed.put("tokenValue", tokenValue == null ? "" : tokenValue);
    parsed.put("baseUrl", baseUrl == null ? "" : normalizeBaseUrl(baseUrl));
    parsed.put("provider", provider == null ? "CCSwitch" : provider);
    parsed.put("category", provider == null ? "CCSwitch" : provider);
    parsed.put("name", provider == null ? "CC Switch 导入" : provider + " 导入");
    parsed.put("note", "通过 CC Switch / cmdjson 一键导入");
    return parsed;
  }

  private static void collectJsonLikeValues(String text, Map<String, String> values) {
    String compact = text.replace("\r", "").replace("\n", " ");
    String[] valueKeys = {
        "_type", "tokenValue", "token", "apiKey", "apikey", "key", "accessToken", "authToken",
        "baseUrl", "base_url", "apiBase", "api_base", "endpoint", "url", "host",
        "provider", "providerName", "name", "modelProvider", "channel", "platform"
    };
    for (String key : valueKeys) {
      java.util.regex.Matcher matcher = java.util.regex.Pattern
          .compile("[\\\"']?" + java.util.regex.Pattern.quote(key) + "[\\\"']?\\s*[:=]\\s*[\\\"']([^\\\"']+)[\\\"']")
          .matcher(compact);
      if (matcher.find()) {
        values.putIfAbsent(key, trimWrapping(matcher.group(1)));
      }
    }
  }

  private static String firstNonBlank(Map<String, String> values, String... keys) {
    for (String key : keys) {
      String value = values.get(key);
      if (value != null && !value.isBlank()) {
        return value.trim();
      }
    }
    return null;
  }

  private static String trimWrapping(String value) {
    String result = value == null ? "" : value.trim();
    while ((result.startsWith("\"") && result.endsWith("\""))
        || (result.startsWith("'") && result.endsWith("'"))) {
      result = result.substring(1, result.length() - 1).trim();
    }
    if (result.endsWith(",") || result.endsWith(";")) {
      result = result.substring(0, result.length() - 1).trim();
    }
    return result;
  }

  private static String normalizeBaseUrl(String baseUrl) {
    String value = trimWrapping(baseUrl);
    if (value.startsWith("http://") || value.startsWith("https://")) {
      return value;
    }
    return value;
  }

  private static String maskToken(String token) {
    if (token == null || token.isBlank()) {
      return "";
    }
    String value = token.trim();
    if (value.length() <= 8) {
      return value.substring(0, Math.min(2, value.length())) + "****";
    }
    return value.substring(0, Math.min(5, value.length())) + "****" + value.substring(value.length() - 4);
  }

  // 分组固定几类，非法值归到「其他」，方便前台按组展示与一键导入
  private static final java.util.Set<String> GROUPS =
      java.util.Set.of("Claude Code", "Codex", "GPT", "Opus", "Grok", "国产模型", "其他");

  private static String normalizeGroup(String group) {
    if (group != null && GROUPS.contains(group.trim())) {
      return group.trim();
    }
    return "Claude Code";
  }

  private static String normalizeStatus(String status) {
    if ("不可用".equals(status)) {
      return "不可用";
    }
    if ("已抢空".equals(status)) {
      return "已抢空";
    }
    if ("已失效".equals(status)) {
      return "已失效";
    }
    return "可用";
  }

  private static String emptyToNull(String value) {
    return value == null || value.isBlank() ? null : value.trim();
  }

  private static String safe(String value, String defaultValue) {
    return (value == null || value.isBlank()) ? defaultValue : value.trim();
  }
}
