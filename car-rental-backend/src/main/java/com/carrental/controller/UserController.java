package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.User;
import com.carrental.service.UserService;
import com.carrental.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public Result<UserVO> me() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserVO user = userService.getByUsername(username);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    @PutMapping("/me")
    public Result<Void> updateMe(@RequestBody User user) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User exist = userService.getEntityByUsername(username);
        if (exist == null) return Result.error("用户不存在");
        exist.setNickname(user.getNickname());
        exist.setPhone(user.getPhone());
        exist.setEmail(user.getEmail());
        exist.setDriverLicenseNo(user.getDriverLicenseNo());
        exist.setDriverLicenseExpiry(user.getDriverLicenseExpiry());
        exist.setDriverLicenseImage(user.getDriverLicenseImage());
        userService.updateUser(exist);
        return Result.success();
    }
}
