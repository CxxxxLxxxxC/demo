package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.Promotion;
import com.carrental.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/promotions")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @GetMapping("/active")
    public Result<List<Promotion>> listActive() {
        return Result.success(promotionService.listActive());
    }
}
