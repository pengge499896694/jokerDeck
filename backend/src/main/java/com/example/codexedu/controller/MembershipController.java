package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.CreateRedeemCodeRequest;
import com.example.codexedu.entity.MemberPlan;
import com.example.codexedu.entity.RedeemRequest;
import com.example.codexedu.entity.RedeemCodeRow;
import com.example.codexedu.service.AdminDataService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/membership")
public class MembershipController {
  private final AdminDataService dataService;

  public MembershipController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping("/plans")
  public ApiResponse<List<MemberPlan>> listPlans() {
    return ApiResponse.ok(dataService.plans());
  }

  @GetMapping("/codes")
  public ApiResponse<List<RedeemCodeRow>> listCodes() {
    return ApiResponse.ok(dataService.codes());
  }

  @PostMapping("/codes")
  public ApiResponse<RedeemCodeRow> createCode(@Valid @RequestBody CreateRedeemCodeRequest request) {
    return ApiResponse.ok(dataService.createCode(request));
  }

  @PostMapping("/redeem")
  public ApiResponse<RedeemCodeRow> redeem(@Valid @RequestBody RedeemRequest request) {
    return ApiResponse.ok(dataService.redeem(request));
  }

  @DeleteMapping("/plans/{id}")
  public ApiResponse<Void> deletePlan(@PathVariable long id) {
    dataService.deletePlan(id);
    return ApiResponse.ok(null);
  }

  @DeleteMapping("/codes/{id}")
  public ApiResponse<Void> deleteCode(@PathVariable long id) {
    dataService.deleteCode(id);
    return ApiResponse.ok(null);
  }
}
