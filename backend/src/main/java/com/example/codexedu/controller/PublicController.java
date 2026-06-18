package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.TutorialHomeData;
import com.example.codexedu.service.AdminDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class PublicController {
  private final AdminDataService dataService;

  public PublicController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping("/home")
  public ApiResponse<TutorialHomeData> home() {
    return ApiResponse.ok(dataService.tutorialHome());
  }
}
