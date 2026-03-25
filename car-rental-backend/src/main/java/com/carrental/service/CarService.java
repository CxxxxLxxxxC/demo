package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.entity.Car;
import com.carrental.mapper.CarMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarMapper carMapper;

    public Page<Car> page(Long current, Long size, String keyword, String brand, Integer seats,
                          BigDecimal minPrice, BigDecimal maxPrice, Integer status) {
        LambdaQueryWrapper<Car> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Car::getBrand, keyword)
                    .or().like(Car::getModel, keyword)
                    .or().like(Car::getLicensePlate, keyword));
        }
        if (StringUtils.hasText(brand)) {
            wrapper.eq(Car::getBrand, brand);
        }
        if (seats != null) {
            wrapper.eq(Car::getSeats, seats);
        }
        if (minPrice != null) {
            wrapper.ge(Car::getDailyPrice, minPrice);
        }
        if (maxPrice != null) {
            wrapper.le(Car::getDailyPrice, maxPrice);
        }
        if (status != null) {
            wrapper.eq(Car::getStatus, status);
        } else {
            wrapper.eq(Car::getStatus, 1); // 默认只查可租
        }
        wrapper.orderByDesc(Car::getCreateTime);
        return carMapper.selectPage(new Page<>(current, size), wrapper);
    }

    public Car getById(Long id) {
        return carMapper.selectById(id);
    }

    public void save(Car car) {
        carMapper.insert(car);
    }

    public void update(Car car) {
        carMapper.updateById(car);
    }

    public void delete(Long id) {
        carMapper.deleteById(id);
    }
}
