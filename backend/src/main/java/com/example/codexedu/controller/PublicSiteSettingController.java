package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.SiteSettingRow;
import com.example.codexedu.service.SiteSettingService;
import org.springframework.web.bind.annotation.*;

/** 前台：站点介绍（「网站介绍」弹框内容）。 */
@RestController
@RequestMapping("/api/public/site-settings")
public class PublicSiteSettingController {
  private final SiteSettingService service;

  public PublicSiteSettingController(SiteSettingService service) {
    this.service = service;
  }

  @GetMapping
  public ApiResponse<SiteSettingRow> get() {
    return ApiResponse.ok(service.get());
  }
}
