package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.SiteSettingRow;
import com.example.codexedu.service.SiteSettingService;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** 后台：站点介绍配置（前台「网站介绍」弹框内容）。 */
@RestController
@RequestMapping("/api/admin/site-settings")
public class AdminSiteSettingController {
  private final SiteSettingService service;

  public AdminSiteSettingController(SiteSettingService service) {
    this.service = service;
  }

  @GetMapping
  public ApiResponse<SiteSettingRow> get() {
    return ApiResponse.ok(service.get());
  }

  @PutMapping
  public ApiResponse<SiteSettingRow> save(@RequestBody Map<String, String> body) {
    return ApiResponse.ok(service.save(body.get("introTitle"), body.get("introContent")));
  }
}
