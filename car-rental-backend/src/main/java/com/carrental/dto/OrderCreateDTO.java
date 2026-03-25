package com.carrental.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderCreateDTO {
    @NotNull(message = "车辆ID不能为空")
    private Long carId;
    @NotNull(message = "取车门店不能为空")
    private Long pickupStoreId;
    @NotNull(message = "还车门店不能为空")
    private Long returnStoreId;
    @NotNull(message = "取车时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime pickupTime;
    @NotNull(message = "还车时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime returnTime;
    private Long promotionId;
}
