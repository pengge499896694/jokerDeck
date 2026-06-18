package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.NavHomeData;
import com.example.codexedu.service.AdminDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class NavigationController {
  private final AdminDataService dataService;

  public NavigationController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping("/navigation")
  public ApiResponse<NavHomeData> navigation() {
    return ApiResponse.ok(dataService.navHome());
  }
}
