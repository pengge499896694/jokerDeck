package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.AuthUser;
import com.example.codexedu.entity.LoginRequest;
import com.example.codexedu.entity.RegisterRequest;
import com.example.codexedu.service.AdminDataService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final AdminDataService dataService;

  public AuthController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @PostMapping("/login")
  public ApiResponse<AuthUser> login(@Valid @RequestBody LoginRequest request) {
    return ApiResponse.ok(dataService.login(request));
  }

  @PostMapping("/register")
  public ApiResponse<AuthUser> register(@Valid @RequestBody RegisterRequest request, HttpServletRequest httpRequest) {
    String ip = resolveClientIp(httpRequest);
    return ApiResponse.ok(dataService.register(request, ip));
  }

  private String resolveClientIp(HttpServletRequest request) {
    String ip = request.getHeader("X-Forwarded-For");
    if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
      ip = request.getHeader("X-Real-IP");
    }
    if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
      ip = request.getRemoteAddr();
    } else {
      ip = ip.split(",")[0].trim();
    }
    if ("0:0:0:0:0:0:0:1".equals(ip) || "::1".equals(ip)) {
      ip = "127.0.0.1";
    }
    return ip;
  }
}
