package org.example.bookw.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.bookw.common.Result;
import org.example.bookw.entity.User;
import org.example.bookw.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "用户管理")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public Result<User> getCurrentUser(@AuthenticationPrincipal User currentUser) {
        return Result.success(currentUser);
    }

    @Operation(summary = "更新个人信息")
    @PutMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public Result<User> updateProfile(@AuthenticationPrincipal User currentUser, @RequestBody User user) {
        user.setId(currentUser.getId());
        return Result.success(userService.update(user));
    }

    @Operation(summary = "分页查询用户列表（管理员）")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Page<User>> list(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size) {
        return Result.success(userService.findAll(PageRequest.of(page, size)));
    }

    @Operation(summary = "删除用户（管理员）")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> delete(@PathVariable Long id) {
        userService.deleteById(id);
        return Result.success();
    }
}
