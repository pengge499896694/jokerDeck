package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.CreateRoleRequest;
import com.example.codexedu.entity.PermissionRow;
import com.example.codexedu.entity.RoleRow;
import com.example.codexedu.service.AdminDataService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RolePermissionController {
  private final AdminDataService dataService;

  public RolePermissionController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping("/roles")
  public ApiResponse<List<RoleRow>> listRoles() {
    return ApiResponse.ok(dataService.roles());
  }

  @PostMapping("/roles")
  public ApiResponse<RoleRow> createRole(@Valid @RequestBody CreateRoleRequest request) {
    return ApiResponse.ok(dataService.createRole(request));
  }

  @GetMapping("/permissions")
  public ApiResponse<List<PermissionRow>> listPermissions() {
    return ApiResponse.ok(dataService.permissions());
  }
}
