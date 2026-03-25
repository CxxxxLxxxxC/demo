package com.carrental.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.carrental.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("car")
public class Car extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String brand;
    private String model;
    private String licensePlate;
    private String color;
    private Integer seats;
    private String transmission;
    private String fuelType;
    private BigDecimal dailyPrice;
    private String imageUrl;
    private String images;
    private String description;
    private Integer status;
    private Long storeId;
}
