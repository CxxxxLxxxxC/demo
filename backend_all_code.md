### Module: com.carrental.common
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\common\BaseEntity.java.FullName
package com.carrental.common;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public abstract class BaseEntity {
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    @TableLogic
    private Integer deleted;
}

### Module: com.carrental.common
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\common\PageResult.java.FullName
package com.carrental.common;

import lombok.Data;

import java.util.List;

@Data
public class PageResult<T> {
    private List<T> records;
    private long total;
    private long size;
    private long current;
    private long pages;

    public static <T> PageResult<T> of(List<T> records, long total, long size, long current) {
        PageResult<T> result = new PageResult<>();
        result.setRecords(records);
        result.setTotal(total);
        result.setSize(size);
        result.setCurrent(current);
        result.setPages((total + size - 1) / size);
        return result;
    }
}

### Module: com.carrental.common
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\common\Result.java.FullName
package com.carrental.common;

import lombok.Data;

@Data
public class Result<T> {
    private int code;
    private String message;
    private T data;

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success() {
        return success(null);
    }

    public static <T> Result<T> error(int code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        result.setData(null);
        return result;
    }

    public static <T> Result<T> error(String message) {
        return error(500, message);
    }
}

### Module: com.carrental.config
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\config\CorsConfig.java.FullName
package com.carrental.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}

### Module: com.carrental.config
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\config\DataInitializer.java.FullName
package com.carrental.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.carrental.entity.Car;
import com.carrental.entity.Store;
import com.carrental.entity.User;
import com.carrental.mapper.CarMapper;
import com.carrental.mapper.StoreMapper;
import com.carrental.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserMapper userMapper;
    private final StoreMapper storeMapper;
    private final CarMapper carMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUsername, "admin")) == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setNickname("绯荤粺绠＄悊鍛?);
            admin.setRole("ADMIN");
            admin.setStatus(1);
            userMapper.insert(admin);
        }
        initStoresAndCars();
    }

    private void initStoresAndCars() {
        if (carMapper.selectCount(null) > 0) return;
        if (storeMapper.selectCount(null) == 0) {
            Store s1 = new Store();
            s1.setName("鍖椾含鏈濋槼搴?);
            s1.setAddress("鍖椾含甯傛湞闃冲尯寤哄浗璺?8鍙?);
            s1.setPhone("010-12345678");
            s1.setBusinessHours("8:00-20:00");
            storeMapper.insert(s1);
            Store s2 = new Store();
            s2.setName("涓婃捣娴︿笢搴?);
            s2.setAddress("涓婃捣甯傛郸涓滄柊鍖洪檰瀹跺槾鐜矾1000鍙?);
            s2.setPhone("021-87654321");
            s2.setBusinessHours("8:00-20:00");
            storeMapper.insert(s2);
        }

        List<Car> cars = List.of(
            car("澶т紬", "甯曡惃鐗?, "浜珹12345", "榛戣壊", 5, "AUTO", "姹芥补", new BigDecimal("299"), "/images/澶т紬甯曡惃鐗?jpg"),
            car("澶т紬", "鏈楅€?, "浜珹12346", "鐧借壊", 5, "AUTO", "姹芥补", new BigDecimal("199"), "/images/澶т紬鏈楅€?jpg"),
            car("涓扮敯", "鍑編鐟?, "浜珹12347", "閾惰壊", 5, "AUTO", "姹芥补", new BigDecimal("299"), "/images/涓扮敯鍑編鐟?jpg"),
            car("涓扮敯", "鍗＄綏鎷?, "浜珹12348", "鐧借壊", 5, "AUTO", "姹芥补", new BigDecimal("199"), "/images/涓扮敯鍗＄綏鎷?jpg"),
            car("鏈敯", "闆呴榿", "浜珹12349", "榛戣壊", 5, "AUTO", "姹芥补", new BigDecimal("299"), "/images/鏈敯闆呴榿.jpg"),
            car("鏈敯", "鎬濆煙", "浜珹12350", "绾㈣壊", 5, "AUTO", "姹芥补", new BigDecimal("249"), "/images/鏈敯鎬濆煙.jpg"),
            car("瀹濋┈", "3绯?, "浜珹12351", "鐧借壊", 5, "AUTO", "姹芥补", new BigDecimal("499"), "/images/瀹濋┈3绯?jpg"),
            car("瀹濋┈", "5绯?, "浜珹12352", "榛戣壊", 5, "AUTO", "姹芥补", new BigDecimal("699"), "/images/瀹濋┈5绯?jpg"),
            car("濂旈┌", "C绾?, "浜珹12353", "榛戣壊", 5, "AUTO", "姹芥补", new BigDecimal("599"), "/images/濂旈┌C绾?jpg"),
            car("濂旈┌", "E绾?, "浜珹12354", "閾惰壊", 5, "AUTO", "姹芥补", new BigDecimal("799"), "/images/濂旈┌E绾?jpg")
        );
        for (Car c : cars) carMapper.insert(c);
    }

    private Car car(String brand, String model, String plate, String color, int seats, String trans, String fuel, BigDecimal price, String imageUrl) {
        Car c = new Car();
        c.setBrand(brand);
        c.setModel(model);
        c.setLicensePlate(plate);
        c.setColor(color);
        c.setSeats(seats);
        c.setTransmission(trans);
        c.setFuelType(fuel);
        c.setDailyPrice(price);
        c.setStatus(1);
        c.setImageUrl(imageUrl);
        return c;
    }
}

### Module: com.carrental.config
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\config\JacksonConfig.java.FullName
package com.carrental.config;

import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Configuration
public class JacksonConfig {

    private static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern(DATETIME_FORMAT);

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jacksonCustomizer() {
        return builder -> {
            JavaTimeModule module = new JavaTimeModule();
            module.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DATETIME_FORMATTER));
            module.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DATETIME_FORMATTER));
            builder.modules(module);
            builder.featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        };
    }
}

### Module: com.carrental.config
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\config\MybatisPlusConfig.java.FullName
package com.carrental.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class MybatisPlusConfig {

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }

    @Bean
    public MetaObjectHandler metaObjectHandler() {
        return new MetaObjectHandler() {
            @Override
            public void insertFill(MetaObject metaObject) {
                this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
                this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
                this.strictInsertFill(metaObject, "deleted", Integer.class, 0);
            }

            @Override
            public void updateFill(MetaObject metaObject) {
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
            }
        };
    }
}

### Module: com.carrental.controller.admin
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\admin\AdminAnnouncementController.java.FullName
package com.carrental.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.common.PageResult;
import com.carrental.common.Result;
import com.carrental.entity.Announcement;
import com.carrental.service.AnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/announcements")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminAnnouncementController {

    private final AnnouncementService announcementService;

    @GetMapping
    public Result<PageResult<Announcement>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size
    ) {
        Page<Announcement> page = announcementService.adminPage(current, size);
        return Result.success(PageResult.of(page.getRecords(), page.getTotal(), page.getSize(), page.getCurrent()));
    }

    @PostMapping
    public Result<Void> save(@RequestBody Announcement announcement) {
        announcementService.save(announcement);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Announcement announcement) {
        announcement.setId(id);
        announcementService.update(announcement);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        announcementService.delete(id);
        return Result.success();
    }
}

### Module: com.carrental.controller.admin
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\admin\AdminCarController.java.FullName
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
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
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

### Module: com.carrental.controller.admin
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\admin\AdminOrderController.java.FullName
package com.carrental.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.common.PageResult;
import com.carrental.common.Result;
import com.carrental.entity.Order;
import com.carrental.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/orders")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminOrderController {

    private final OrderService orderService;

    @GetMapping
    public Result<PageResult<Order>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status
    ) {
        Page<Order> page = orderService.adminPage(current, size, keyword, status);
        return Result.success(PageResult.of(page.getRecords(), page.getTotal(), page.getSize(), page.getCurrent()));
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam String status) {
        orderService.adminUpdateStatus(id, status);
        return Result.success();
    }
}

### Module: com.carrental.controller.admin
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\admin\AdminPromotionController.java.FullName
package com.carrental.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.common.PageResult;
import com.carrental.common.Result;
import com.carrental.entity.Promotion;
import com.carrental.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/promotions")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminPromotionController {

    private final PromotionService promotionService;

    @GetMapping
    public Result<PageResult<Promotion>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size
    ) {
        Page<Promotion> page = promotionService.adminPage(current, size);
        return Result.success(PageResult.of(page.getRecords(), page.getTotal(), page.getSize(), page.getCurrent()));
    }

    @PostMapping
    public Result<Void> save(@RequestBody Promotion promotion) {
        promotionService.save(promotion);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Promotion promotion) {
        promotion.setId(id);
        promotionService.update(promotion);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        promotionService.delete(id);
        return Result.success();
    }
}

### Module: com.carrental.controller.admin
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\admin\AdminStatsController.java.FullName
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

### Module: com.carrental.controller.admin
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\admin\AdminStoreController.java.FullName
package com.carrental.controller.admin;

import com.carrental.common.Result;
import com.carrental.entity.Store;
import com.carrental.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/stores")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminStoreController {

    private final StoreService storeService;

    @GetMapping
    public Result<List<Store>> list() {
        return Result.success(storeService.list());
    }

    @PostMapping
    public Result<Void> save(@RequestBody Store store) {
        storeService.save(store);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Store store) {
        store.setId(id);
        storeService.update(store);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        storeService.delete(id);
        return Result.success();
    }
}

### Module: com.carrental.controller.admin
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\admin\AdminUserController.java.FullName
package com.carrental.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.common.PageResult;
import com.carrental.common.Result;
import com.carrental.entity.User;
import com.carrental.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public Result<PageResult<User>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String keyword
    ) {
        Page<User> page = userService.adminPage(current, size, keyword);
        return Result.success(PageResult.of(page.getRecords(), page.getTotal(), page.getSize(), page.getCurrent()));
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        userService.updateStatus(id, status);
        return Result.success();
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\AnnouncementController.java.FullName
package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.Announcement;
import com.carrental.service.AnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;

    @GetMapping
    public Result<List<Announcement>> list() {
        return Result.success(announcementService.listVisible());
    }

    @GetMapping("/{id}")
    public Result<Announcement> getById(@PathVariable Long id) {
        return Result.success(announcementService.getById(id));
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\AuthController.java.FullName
package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.dto.LoginDTO;
import com.carrental.dto.RegisterDTO;
import com.carrental.service.AuthService;
import com.carrental.vo.LoginVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        return Result.success(authService.login(dto));
    }

    @PostMapping("/register")
    public Result<LoginVO> register(@Valid @RequestBody RegisterDTO dto) {
        return Result.success(authService.register(dto));
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\CarController.java.FullName
package com.carrental.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.common.PageResult;
import com.carrental.common.Result;
import com.carrental.entity.Car;
import com.carrental.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @GetMapping
    public Result<PageResult<Car>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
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

    @GetMapping("/{id}")
    public Result<Car> getById(@PathVariable Long id) {
        return Result.success(carService.getById(id));
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\FavoriteController.java.FullName
package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.Car;
import com.carrental.service.FavoriteService;
import com.carrental.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final UserService userService;

    @GetMapping
    public Result<List<Car>> list() {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        return Result.success(favoriteService.listByUserId(userId));
    }

    @PostMapping("/{carId}")
    public Result<Void> add(@PathVariable Long carId) {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        favoriteService.add(userId, carId);
        return Result.success();
    }

    @DeleteMapping("/{carId}")
    public Result<Void> remove(@PathVariable Long carId) {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        favoriteService.remove(userId, carId);
        return Result.success();
    }

    @GetMapping("/check/{carId}")
    public Result<Boolean> check(@PathVariable Long carId) {
        Long userId = userService.getEntityByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()
        ).getId();
        return Result.success(favoriteService.isFavorited(userId, carId));
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\HealthController.java.FullName
package com.carrental.controller;

import com.carrental.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping
public class HealthController {

    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        return Result.success(Map.of(
                "status", "ok",
                "message", "姹借溅绉熻祦绯荤粺鍚庣杩愯姝ｅ父"
        ));
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\OrderController.java.FullName
package com.carrental.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.common.PageResult;
import com.carrental.common.Result;
import com.carrental.dto.OrderCreateDTO;
import com.carrental.entity.Order;
import com.carrental.service.OrderService;
import com.carrental.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    private Long getCurrentUserId() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userService.getEntityByUsername(username).getId();
    }

    @PostMapping
    public Result<Order> create(@Valid @RequestBody OrderCreateDTO dto) {
        return Result.success(orderService.create(getCurrentUserId(), dto));
    }

    @GetMapping("/my")
    public Result<PageResult<Order>> myOrders(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size
    ) {
        Page<Order> page = orderService.userOrders(getCurrentUserId(), current, size);
        return Result.success(PageResult.of(page.getRecords(), page.getTotal(), page.getSize(), page.getCurrent()));
    }

    @GetMapping("/{id}")
    public Result<Order> getById(@PathVariable Long id) {
        Order order = orderService.getById(id);
        if (order == null || !order.getUserId().equals(getCurrentUserId())) {
            return Result.error("璁㈠崟涓嶅瓨鍦?);
        }
        return Result.success(order);
    }

    @PostMapping("/{id}/pay")
    public Result<Void> pay(@PathVariable Long id) {
        orderService.pay(id, getCurrentUserId());
        return Result.success();
    }

    @PostMapping("/{id}/cancel")
    public Result<Void> cancel(@PathVariable Long id) {
        orderService.cancel(id, getCurrentUserId());
        return Result.success();
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\PromotionController.java.FullName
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

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\StoreController.java.FullName
package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.Store;
import com.carrental.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stores")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @GetMapping
    public Result<List<Store>> list() {
        return Result.success(storeService.list());
    }

    @GetMapping("/{id}")
    public Result<Store> getById(@PathVariable Long id) {
        return Result.success(storeService.getById(id));
    }
}

### Module: com.carrental.controller
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\controller\UserController.java.FullName
package com.carrental.controller;

import com.carrental.common.Result;
import com.carrental.entity.User;
import com.carrental.service.UserService;
import com.carrental.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public Result<UserVO> me() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserVO user = userService.getByUsername(username);
        if (user == null) {
            return Result.error("鐢ㄦ埛涓嶅瓨鍦?);
        }
        return Result.success(user);
    }

    @PutMapping("/me")
    public Result<Void> updateMe(@RequestBody User user) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User exist = userService.getEntityByUsername(username);
        if (exist == null) return Result.error("鐢ㄦ埛涓嶅瓨鍦?);
        exist.setNickname(user.getNickname());
        exist.setPhone(user.getPhone());
        exist.setEmail(user.getEmail());
        exist.setDriverLicenseNo(user.getDriverLicenseNo());
        exist.setDriverLicenseExpiry(user.getDriverLicenseExpiry());
        exist.setDriverLicenseImage(user.getDriverLicenseImage());
        userService.updateUser(exist);
        return Result.success();
    }
}

### Module: com.carrental.dto
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\dto\LoginDTO.java.FullName
package com.carrental.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDTO {
    @NotBlank(message = "鐢ㄦ埛鍚嶄笉鑳戒负绌?)
    private String username;
    @NotBlank(message = "瀵嗙爜涓嶈兘涓虹┖")
    private String password;
}

### Module: com.carrental.dto
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\dto\OrderCreateDTO.java.FullName
package com.carrental.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderCreateDTO {
    @NotNull(message = "杞﹁締ID涓嶈兘涓虹┖")
    private Long carId;
    @NotNull(message = "鍙栬溅闂ㄥ簵涓嶈兘涓虹┖")
    private Long pickupStoreId;
    @NotNull(message = "杩樿溅闂ㄥ簵涓嶈兘涓虹┖")
    private Long returnStoreId;
    @NotNull(message = "鍙栬溅鏃堕棿涓嶈兘涓虹┖")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime pickupTime;
    @NotNull(message = "杩樿溅鏃堕棿涓嶈兘涓虹┖")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime returnTime;
    private Long promotionId;
}

### Module: com.carrental.dto
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\dto\RegisterDTO.java.FullName
package com.carrental.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterDTO {
    @NotBlank(message = "鐢ㄦ埛鍚嶄笉鑳戒负绌?)
    @Size(min = 3, max = 50)
    private String username;
    @NotBlank(message = "瀵嗙爜涓嶈兘涓虹┖")
    @Size(min = 6, max = 20)
    private String password;
    private String nickname;
    private String phone;
    private String email;
}

### Module: com.carrental.entity
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\entity\Announcement.java.FullName
package com.carrental.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.carrental.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("announcement")
public class Announcement extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String content;
    private String type;
    private Integer status;
}

### Module: com.carrental.entity
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\entity\Car.java.FullName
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

### Module: com.carrental.entity
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\entity\Favorite.java.FullName
package com.carrental.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("favorite")
public class Favorite {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long carId;
    private LocalDateTime createTime;
}

### Module: com.carrental.entity
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\entity\Order.java.FullName
package com.carrental.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.carrental.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("`order`")
public class Order extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;
    private Long userId;
    private Long carId;
    private Long pickupStoreId;
    private Long returnStoreId;
    private LocalDateTime pickupTime;
    private LocalDateTime returnTime;
    private Integer days;
    private BigDecimal dailyPrice;
    private BigDecimal totalAmount;
    private BigDecimal discountAmount;
    private BigDecimal payAmount;
    private Long promotionId;
    private String status;
    private LocalDateTime payTime;
}

### Module: com.carrental.entity
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\entity\Promotion.java.FullName
package com.carrental.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.carrental.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("promotion")
public class Promotion extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String type;
    private BigDecimal discountRate;
    private BigDecimal minAmount;
    private BigDecimal reduceAmount;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer status;
}

### Module: com.carrental.entity
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\entity\Store.java.FullName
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
@TableName("store")
public class Store extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String address;
    private String phone;
    private String businessHours;
    private BigDecimal longitude;
    private BigDecimal latitude;
}

### Module: com.carrental.entity
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\entity\User.java.FullName
package com.carrental.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.carrental.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("user")
public class User extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String phone;
    private String email;
    private String avatar;
    private String role;
    private Integer status;
    private String driverLicenseNo;
    private LocalDate driverLicenseExpiry;
    private String driverLicenseImage;
}

### Module: com.carrental.exception
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\exception\GlobalExceptionHandler.java.FullName
package com.carrental.exception;

import com.carrental.common.Result;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.OK)
    public Result<?> handleRuntime(RuntimeException e) {
        return Result.error(e.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public Result<?> handleAccessDenied() {
        return Result.error(403, "鏃犳潈闄愯闂?);
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<?> handleValidation(Exception e) {
        String msg = "鍙傛暟鏍￠獙澶辫触";
        if (e instanceof MethodArgumentNotValidException ex) {
            if (ex.getBindingResult().hasErrors() && ex.getBindingResult().getFieldError() != null) {
                msg = ex.getBindingResult().getFieldError().getDefaultMessage();
            }
        }
        return Result.error(400, msg);
    }
}

### Module: com.carrental.mapper
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\mapper\AnnouncementMapper.java.FullName
package com.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.carrental.entity.Announcement;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AnnouncementMapper extends BaseMapper<Announcement> {
}

### Module: com.carrental.mapper
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\mapper\CarMapper.java.FullName
package com.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.carrental.entity.Car;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CarMapper extends BaseMapper<Car> {
}

### Module: com.carrental.mapper
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\mapper\FavoriteMapper.java.FullName
package com.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.carrental.entity.Favorite;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FavoriteMapper extends BaseMapper<Favorite> {
}

### Module: com.carrental.mapper
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\mapper\OrderMapper.java.FullName
package com.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.carrental.entity.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}

### Module: com.carrental.mapper
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\mapper\PromotionMapper.java.FullName
package com.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.carrental.entity.Promotion;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionMapper extends BaseMapper<Promotion> {
}

### Module: com.carrental.mapper
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\mapper\StoreMapper.java.FullName
package com.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.carrental.entity.Store;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StoreMapper extends BaseMapper<Store> {
}

### Module: com.carrental.mapper
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\mapper\UserMapper.java.FullName
package com.carrental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.carrental.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}

### Module: com.carrental.security
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\security\JwtAuthenticationFilter.java.FullName
package com.carrental.security;

import com.carrental.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.hasText(token)) {
                String username = jwtUtil.getUsernameFromToken(token);
                String role = jwtUtil.getRoleFromToken(token);
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    List<SimpleGrantedAuthority> authorities = Collections.singletonList(
                            new SimpleGrantedAuthority("ROLE_" + (role != null ? role : "USER"))
                    );
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            username, null, authorities
                    );
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        } catch (Exception e) {
            // 蹇界暐鏃犳晥token
        }
        filterChain.doFilter(request, response);
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}

### Module: com.carrental.security
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\security\SecurityConfig.java.FullName
package com.carrental.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private static final String[] PUBLIC_URLS = {
            "/auth/login",
            "/auth/register",
            "/auth/forgot-password",
            "/cars/**",
            "/stores/**",
            "/announcements/**",
            "/promotions/active"
    };

    private static final String[] ADMIN_URLS = {
            "/admin/**"
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PUBLIC_URLS).permitAll()
                        .requestMatchers(ADMIN_URLS).hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\AnnouncementService.java.FullName
package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.entity.Announcement;
import com.carrental.mapper.AnnouncementMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnouncementService {

    private final AnnouncementMapper announcementMapper;

    public List<Announcement> listVisible() {
        return announcementMapper.selectList(
                new LambdaQueryWrapper<Announcement>()
                        .eq(Announcement::getStatus, 1)
                        .orderByDesc(Announcement::getCreateTime)
        );
    }

    public Page<Announcement> adminPage(long current, long size) {
        return announcementMapper.selectPage(new Page<>(current, size),
                new LambdaQueryWrapper<Announcement>().orderByDesc(Announcement::getCreateTime));
    }

    public Announcement getById(Long id) {
        return announcementMapper.selectById(id);
    }

    public void save(Announcement announcement) {
        announcementMapper.insert(announcement);
    }

    public void update(Announcement announcement) {
        announcementMapper.updateById(announcement);
    }

    public void delete(Long id) {
        announcementMapper.deleteById(id);
    }
}

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\AuthService.java.FullName
package com.carrental.service;

import com.carrental.dto.LoginDTO;
import com.carrental.dto.RegisterDTO;
import com.carrental.entity.User;
import com.carrental.mapper.UserMapper;
import com.carrental.util.JwtUtil;
import com.carrental.vo.LoginVO;
import com.carrental.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginVO login(LoginDTO dto) {
        User user = userMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<User>()
                        .eq(User::getUsername, dto.getUsername())
        );
        if (user == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("鐢ㄦ埛鍚嶆垨瀵嗙爜閿欒");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new RuntimeException("璐﹀彿宸茶绂佺敤");
        }
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return new LoginVO(token, toUserVO(user));
    }

    public LoginVO register(RegisterDTO dto) {
        Long count = userMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<User>()
                        .eq(User::getUsername, dto.getUsername())
        );
        if (count > 0) {
            throw new RuntimeException("鐢ㄦ埛鍚嶅凡瀛樺湪");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setNickname(dto.getNickname() != null ? dto.getNickname() : dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());
        user.setRole("USER");
        user.setStatus(1);
        userMapper.insert(user);
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return new LoginVO(token, toUserVO(user));
    }

    private UserVO toUserVO(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setNickname(user.getNickname());
        vo.setPhone(user.getPhone());
        vo.setEmail(user.getEmail());
        vo.setAvatar(user.getAvatar());
        vo.setRole(user.getRole());
        vo.setStatus(user.getStatus());
        vo.setDriverLicenseNo(user.getDriverLicenseNo());
        vo.setDriverLicenseExpiry(user.getDriverLicenseExpiry());
        vo.setDriverLicenseImage(user.getDriverLicenseImage());
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }
}

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\CarService.java.FullName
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

    public Page<Car> page(long current, long size, String keyword, String brand, Integer seats,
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
            wrapper.eq(Car::getStatus, 1); // 榛樿鍙煡鍙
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

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\FavoriteService.java.FullName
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

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\OrderService.java.FullName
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
            throw new RuntimeException("杞﹁締涓嶅彲绉?);
        }
        long days = java.time.temporal.ChronoUnit.DAYS.between(dto.getPickupTime().toLocalDate(), dto.getReturnTime().toLocalDate());
        if (days < 1) {
            throw new RuntimeException("绉熸湡鑷冲皯1澶?);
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

    public Page<Order> userOrders(Long userId, long current, long size) {
        return orderMapper.selectPage(new Page<>(current, size),
                new LambdaQueryWrapper<Order>().eq(Order::getUserId, userId).orderByDesc(Order::getCreateTime));
    }

    public Page<Order> adminPage(long current, long size, String keyword, String status) {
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
            throw new RuntimeException("璁㈠崟涓嶅瓨鍦?);
        }
        if (!"PENDING".equals(order.getStatus())) {
            throw new RuntimeException("璁㈠崟鐘舵€佷笉鍏佽鏀粯");
        }
        order.setStatus("PAID");
        order.setPayTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }

    public void cancel(Long orderId, Long userId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null || !order.getUserId().equals(userId)) {
            throw new RuntimeException("璁㈠崟涓嶅瓨鍦?);
        }
        if (!"PENDING".equals(order.getStatus())) {
            throw new RuntimeException("鍙兘鍙栨秷寰呮敮浠樿鍗?);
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

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\PromotionService.java.FullName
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

    public Page<Promotion> adminPage(long current, long size) {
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

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\StoreService.java.FullName
package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.carrental.entity.Store;
import com.carrental.mapper.StoreMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreMapper storeMapper;

    public List<Store> list() {
        return storeMapper.selectList(new LambdaQueryWrapper<Store>().orderByAsc(Store::getId));
    }

    public Store getById(Long id) {
        return storeMapper.selectById(id);
    }

    public void save(Store store) {
        storeMapper.insert(store);
    }

    public void update(Store store) {
        storeMapper.updateById(store);
    }

    public void delete(Long id) {
        storeMapper.deleteById(id);
    }
}

### Module: com.carrental.service
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\service\UserService.java.FullName
package com.carrental.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.carrental.entity.User;
import com.carrental.mapper.UserMapper;
import com.carrental.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    public UserVO getByUsername(String username) {
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        return user != null ? toUserVO(user) : null;
    }

    public User getEntityByUsername(String username) {
        return userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
    }

    public Page<User> adminPage(long current, long size, String keyword) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isBlank()) {
            wrapper.and(w -> w.like(User::getUsername, keyword)
                    .or().like(User::getNickname, keyword)
                    .or().like(User::getPhone, keyword));
        }
        return userMapper.selectPage(new Page<>(current, size), wrapper);
    }

    public void updateStatus(Long id, Integer status) {
        User user = new User();
        user.setId(id);
        user.setStatus(status);
        userMapper.updateById(user);
    }

    public void updateUser(User user) {
        userMapper.updateById(user);
    }

    private UserVO toUserVO(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setNickname(user.getNickname());
        vo.setPhone(user.getPhone());
        vo.setEmail(user.getEmail());
        vo.setAvatar(user.getAvatar());
        vo.setRole(user.getRole());
        vo.setStatus(user.getStatus());
        vo.setDriverLicenseNo(user.getDriverLicenseNo());
        vo.setDriverLicenseExpiry(user.getDriverLicenseExpiry());
        vo.setDriverLicenseImage(user.getDriverLicenseImage());
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }
}

### Module: com.carrental.util
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\util\JwtUtil.java.FullName
package com.carrental.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String username, String role) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);
        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }

    public Claims getClaimsFromToken(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getUsernameFromToken(String token) {
        return getClaimsFromToken(token).getSubject();
    }

    public String getRoleFromToken(String token) {
        return (String) getClaimsFromToken(token).get("role");
    }

    public boolean validateToken(String token, String username) {
        try {
            String tokenUsername = getUsernameFromToken(token);
            return tokenUsername.equals(username);
        } catch (Exception e) {
            return false;
        }
    }
}

### Module: com.carrental.vo
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\vo\LoginVO.java.FullName
package com.carrental.vo;

import lombok.Data;

@Data
public class LoginVO {
    private String token;
    private UserVO user;

    public LoginVO(String token, UserVO user) {
        this.token = token;
        this.user = user;
    }
}

### Module: com.carrental.vo
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\vo\UserVO.java.FullName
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

### Module: com.carrental
### C:\Users\Administrator\Desktop\demo\car-rental-backend\src\main\java\com\carrental\CarRentalApplication.java.FullName
package com.carrental;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.carrental.mapper")
public class CarRentalApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarRentalApplication.class, args);
    }
}

