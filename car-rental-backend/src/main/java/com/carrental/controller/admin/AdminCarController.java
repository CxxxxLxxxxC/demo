package com.carrental.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.common.PageResult;
import com.carrental.common.Result;
import com.carrental.entity.Car;
import com.carrental.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/admin/cars")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminCarController {

    private final CarService carService;

    @GetMapping
    public Result<PageResult<Car>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) Integer seats,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Integer status
    ) {
        Page<Car> page = carService.page(current, size, keyword, brand, seats, minPrice, maxPrice, status);
        return Result.success(PageResult.of(page.getRecords(), page.getTotal(), page.getSize(), page.getCurrent()));
    }

    @PostMapping
    public Result<Void> save(@RequestBody Car car) {
        carService.save(car);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Car car) {
        car.setId(id);
        carService.update(car);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        carService.delete(id);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Car> getById(@PathVariable Long id) {
        return Result.success(carService.getById(id));
    }
}
