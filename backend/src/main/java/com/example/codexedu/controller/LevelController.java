package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.LevelRow;
import com.example.codexedu.service.AdminDataService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/levels")
public class LevelController {
  private final AdminDataService dataService;

  public LevelController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping
  public ApiResponse<List<LevelRow>> listLevels() {
    return ApiResponse.ok(dataService.levels());
  }
}
