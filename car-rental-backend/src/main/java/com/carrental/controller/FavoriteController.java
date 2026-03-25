package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.Car;
import com.carrental.service.FavoriteService;
import com.carrental.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final UserService userService;

    @GetMapping
    public Result<List<Car>> list() {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        return Result.success(favoriteService.listByUserId(userId));
    }

    @PostMapping("/{carId}")
    public Result<Void> add(@PathVariable Long carId) {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        favoriteService.add(userId, carId);
        return Result.success();
    }

    @DeleteMapping("/{carId}")
    public Result<Void> remove(@PathVariable Long carId) {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        favoriteService.remove(userId, carId);
        return Result.success();
    }

    @GetMapping("/check/{carId}")
    public Result<Boolean> check(@PathVariable Long carId) {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        return Result.success(favoriteService.isFavorited(userId, carId));
    }
}
