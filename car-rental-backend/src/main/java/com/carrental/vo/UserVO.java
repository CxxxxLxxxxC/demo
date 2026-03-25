package com.carrental.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class UserVO {
    private Long id;
    private String username;
    private String nickname;
    private String phone;
    private String email;
    private String avatar;
    private String role;
    private Integer status;
    private String driverLicenseNo;
    private LocalDate driverLicenseExpiry;
    private String driverLicenseImage;
    private LocalDateTime createTime;
}
