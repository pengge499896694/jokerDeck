package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.ToolItem;
import com.example.codexedu.service.AdminDataService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/tools")
public class ToolController {
  private final AdminDataService dataService;

  public ToolController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping
  public ApiResponse<List<ToolItem>> listTools() {
    return ApiResponse.ok(dataService.adminTools());
  }

  @PostMapping
  public ApiResponse<ToolItem> createTool(@Valid @RequestBody ToolItem tool) {
    return ApiResponse.ok(dataService.createTool(tool));
  }

  @PutMapping("/{id}")
  public ApiResponse<ToolItem> updateTool(@PathVariable long id, @Valid @RequestBody ToolItem tool) {
    return ApiResponse.ok(dataService.updateTool(id, tool));
  }

  @DeleteMapping("/{id}")
  public ApiResponse<Void> deleteTool(@PathVariable long id) {
    dataService.deleteTool(id);
    return ApiResponse.ok(null);
  }
}
