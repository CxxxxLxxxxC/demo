package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.carrental.entity.Car;
import com.carrental.entity.Favorite;
import com.carrental.mapper.CarMapper;
import com.carrental.mapper.FavoriteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteMapper favoriteMapper;
    private final CarMapper carMapper;

    public List<Car> listByUserId(Long userId) {
        List<Favorite> favorites = favoriteMapper.selectList(
                new LambdaQueryWrapper<Favorite>().eq(Favorite::getUserId, userId)
        );
        if (favorites.isEmpty()) return List.of();
        List<Long> carIds = favorites.stream().map(Favorite::getCarId).collect(Collectors.toList());
        return carMapper.selectBatchIds(carIds);
    }

    public void add(Long userId, Long carId) {
        Long count = favoriteMapper.selectCount(
                new LambdaQueryWrapper<Favorite>()
                        .eq(Favorite::getUserId, userId)
                        .eq(Favorite::getCarId, carId)
        );
        if (count > 0) return;
        Favorite f = new Favorite();
        f.setUserId(userId);
        f.setCarId(carId);
        favoriteMapper.insert(f);
    }

    public void remove(Long userId, Long carId) {
        favoriteMapper.delete(
                new LambdaQueryWrapper<Favorite>()
                        .eq(Favorite::getUserId, userId)
                        .eq(Favorite::getCarId, carId)
        );
    }

    public boolean isFavorited(Long userId, Long carId) {
        return favoriteMapper.selectCount(
                new LambdaQueryWrapper<Favorite>()
                        .eq(Favorite::getUserId, userId)
                        .eq(Favorite::getCarId, carId)
        ) > 0;
    }
}
