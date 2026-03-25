package com.carrental.controller.admin;

import com.carrental.common.Result;
import com.carrental.entity.Store;
import com.carrental.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/stores")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminStoreController {

    private final StoreService storeService;

    @GetMapping
    public Result<List<Store>> list() {
        return Result.success(storeService.list());
    }

    @PostMapping
    public Result<Void> save(@RequestBody Store store) {
        storeService.save(store);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Store store) {
        store.setId(id);
        storeService.update(store);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        storeService.delete(id);
        return Result.success();
    }
}
