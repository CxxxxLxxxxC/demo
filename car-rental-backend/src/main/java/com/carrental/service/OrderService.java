package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.dto.OrderCreateDTO;
import com.carrental.entity.Car;
import com.carrental.entity.Order;
import com.carrental.entity.Promotion;
import com.carrental.mapper.CarMapper;
import com.carrental.mapper.OrderMapper;
import com.carrental.mapper.PromotionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderMapper orderMapper;
    private final CarMapper carMapper;
    private final PromotionMapper promotionMapper;

    @Transactional
    public Order create(Long userId, OrderCreateDTO dto) {
        Car car = carMapper.selectById(dto.getCarId());
        if (car == null || car.getStatus() != 1) {
            throw new RuntimeException("车辆不可租");
        }
        long days = java.time.temporal.ChronoUnit.DAYS.between(dto.getPickupTime().toLocalDate(), dto.getReturnTime().toLocalDate());
        if (days < 1) {
            throw new RuntimeException("租期至少1天");
        }
        BigDecimal totalAmount = car.getDailyPrice().multiply(BigDecimal.valueOf(days)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal discountAmount = BigDecimal.ZERO;
        if (dto.getPromotionId() != null) {
            Promotion promo = promotionMapper.selectById(dto.getPromotionId());
            if (promo != null && promo.getStatus() == 1
                    && LocalDateTime.now().isAfter(promo.getStartTime())
                    && LocalDateTime.now().isBefore(promo.getEndTime())) {
                if ("DISCOUNT".equals(promo.getType()) && promo.getDiscountRate() != null) {
                    discountAmount = totalAmount.multiply(BigDecimal.ONE.subtract(promo.getDiscountRate().divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP))).setScale(2, RoundingMode.HALF_UP);
                } else if ("REDUCE".equals(promo.getType()) && promo.getMinAmount() != null && totalAmount.compareTo(promo.getMinAmount()) >= 0 && promo.getReduceAmount() != null) {
                    discountAmount = promo.getReduceAmount();
                }
            }
        }
        BigDecimal payAmount = totalAmount.subtract(discountAmount).max(BigDecimal.ZERO);

        Order order = new Order();
        order.setOrderNo("CR" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        order.setUserId(userId);
        order.setCarId(dto.getCarId());
        order.setPickupStoreId(dto.getPickupStoreId());
        order.setReturnStoreId(dto.getReturnStoreId());
        order.setPickupTime(dto.getPickupTime());
        order.setReturnTime(dto.getReturnTime());
        order.setDays((int) days);
        order.setDailyPrice(car.getDailyPrice());
        order.setTotalAmount(totalAmount);
        order.setDiscountAmount(discountAmount);
        order.setPayAmount(payAmount);
        order.setPromotionId(dto.getPromotionId());
        order.setStatus("PENDING");
        orderMapper.insert(order);
        return order;
    }

    public Page<Order> userOrders(Long userId, Long current, Long size) {
        return orderMapper.selectPage(new Page<>(current, size),
                new LambdaQueryWrapper<Order>().eq(Order::getUserId, userId).orderByDesc(Order::getCreateTime));
    }

    public Page<Order> adminPage(Long current, Long size, String keyword, String status) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isBlank()) {
            wrapper.like(Order::getOrderNo, keyword);
        }
        if (status != null && !status.isBlank()) {
            wrapper.eq(Order::getStatus, status);
        }
        wrapper.orderByDesc(Order::getCreateTime);
        return orderMapper.selectPage(new Page<>(current, size), wrapper);
    }

    public Order getById(Long id) {
        return orderMapper.selectById(id);
    }

    public void pay(Long orderId, Long userId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null || !order.getUserId().equals(userId)) {
            throw new RuntimeException("订单不存在");
        }
        if (!"PENDING".equals(order.getStatus())) {
            throw new RuntimeException("订单状态不允许支付");
        }
        order.setStatus("PAID");
        order.setPayTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }

    public void cancel(Long orderId, Long userId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null || !order.getUserId().equals(userId)) {
            throw new RuntimeException("订单不存在");
        }
        if (!"PENDING".equals(order.getStatus())) {
            throw new RuntimeException("只能取消待支付订单");
        }
        order.setStatus("CANCELLED");
        orderMapper.updateById(order);
    }

    public void adminUpdateStatus(Long id, String status) {
        Order order = new Order();
        order.setId(id);
        order.setStatus(status);
        orderMapper.updateById(order);
    }
}
