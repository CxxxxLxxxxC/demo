package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.Store;
import com.carrental.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stores")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @GetMapping
    public Result<List<Store>> list() {
        return Result.success(storeService.list());
    }

    @GetMapping("/{id}")
    public Result<Store> getById(@PathVariable Long id) {
        return Result.success(storeService.getById(id));
    }
}
