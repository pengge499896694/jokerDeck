package com.example.codexedu.controller;

import com.example.codexedu.common.ApiResponse;
import com.example.codexedu.entity.AuthorizeUserRequest;
import com.example.codexedu.entity.CreateUserRequest;
import com.example.codexedu.entity.ExtendMemberRequest;
import com.example.codexedu.entity.UpdateUserRequest;
import com.example.codexedu.entity.UserRow;
import com.example.codexedu.service.AdminDataService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
  private final AdminDataService dataService;

  public UserController(AdminDataService dataService) {
    this.dataService = dataService;
  }

  @GetMapping
  public ApiResponse<List<UserRow>> listUsers() {
    return ApiResponse.ok(dataService.users());
  }

  @PostMapping
  public ApiResponse<UserRow> createUser(@Valid @RequestBody CreateUserRequest request) {
    return ApiResponse.ok(dataService.createUser(request));
  }

  @PutMapping("/{id}")
  public ApiResponse<UserRow> updateUser(
      @PathVariable long id,
      @Valid @RequestBody UpdateUserRequest request
  ) {
    return ApiResponse.ok(dataService.updateUser(id, request));
  }

  @PatchMapping("/{id}/role")
  public ApiResponse<UserRow> authorizeUser(
      @PathVariable long id,
      @Valid @RequestBody AuthorizeUserRequest request
  ) {
    return ApiResponse.ok(dataService.authorizeUser(id, request));
  }

  @PatchMapping("/{id}/status")
  public ApiResponse<UserRow> updateStatus(
      @PathVariable long id,
      @RequestParam(defaultValue = "启用") String status
  ) {
    return ApiResponse.ok(dataService.updateUserStatus(id, status));
  }

  @PostMapping("/{id}/extend-member")
  public ApiResponse<UserRow> extendMember(
      @PathVariable long id,
      @Valid @RequestBody ExtendMemberRequest request
  ) {
    return ApiResponse.ok(dataService.extendMember(id, request));
  }
}
