package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.IpWhitelistRow;
import com.example.codexedu.service.AdminDataService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/ip")
public class IpManageController {
  private final AdminDataService dataService;

  public IpManageController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping("/whitelist")
  public ApiResponse<List<IpWhitelistRow>> listWhitelist() {
    return ApiResponse.ok(dataService.whitelistedIps());
  }

  @PostMapping("/whitelist")
  public ApiResponse<IpWhitelistRow> addWhitelist(@RequestBody Map<String, String> body) {
    String ip = body.get("ip");
    String note = body.getOrDefault("note", "");
    String createdBy = body.getOrDefault("createdBy", "admin");
    return ApiResponse.ok(dataService.addWhitelistIp(ip, note, createdBy));
  }

  @DeleteMapping("/whitelist/{id}")
  public ApiResponse<Void> removeWhitelist(@PathVariable long id) {
    dataService.removeWhitelistIp(id);
    return ApiResponse.ok(null);
  }

  @GetMapping("/registered")
  public ApiResponse<List<Map<String, Object>>> listRegisteredIps() {
    return ApiResponse.ok(dataService.registeredIps());
  }

  @PostMapping("/clear-user-ip")
  public ApiResponse<Void> clearUserIp(@RequestBody Map<String, String> body) {
    dataService.clearUserIp(body.get("username"));
    return ApiResponse.ok(null);
  }
}
