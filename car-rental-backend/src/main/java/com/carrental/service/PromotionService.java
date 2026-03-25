package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.entity.Promotion;
import com.carrental.mapper.PromotionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionMapper promotionMapper;

    public List<Promotion> listActive() {
        LocalDateTime now = LocalDateTime.now();
        return promotionMapper.selectList(
                new LambdaQueryWrapper<Promotion>()
                        .eq(Promotion::getStatus, 1)
                        .lt(Promotion::getStartTime, now)
                        .gt(Promotion::getEndTime, now)
        );
    }

    public Page<Promotion> adminPage(Long current, Long size) {
        return promotionMapper.selectPage(new Page<>(current, size),
                new LambdaQueryWrapper<Promotion>().orderByDesc(Promotion::getCreateTime));
    }

    public Promotion getById(Long id) {
        return promotionMapper.selectById(id);
    }

    public void save(Promotion promotion) {
        promotionMapper.insert(promotion);
    }

    public void update(Promotion promotion) {
        promotionMapper.updateById(promotion);
    }

    public void delete(Long id) {
        promotionMapper.deleteById(id);
    }
}
