package com.carrental.controller.admin;

import com.carrental.common.Result;
import com.carrental.mapper.CarMapper;
import com.carrental.mapper.OrderMapper;
import com.carrental.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/stats")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminStatsController {

    private final UserMapper userMapper;
    private final CarMapper carMapper;
    private final OrderMapper orderMapper;

    @GetMapping
    public Result<Map<String, Object>> stats() {
        Map<String, Object> map = new HashMap<>();
        map.put("userCount", userMapper.selectCount(null));
        map.put("carCount", carMapper.selectCount(null));
        map.put("orderCount", orderMapper.selectCount(null));
        return Result.success(map);
    }
}
