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
            admin.setNickname("系统管理员");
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
            s1.setName("北京朝阳店");
            s1.setAddress("北京市朝阳区建国路88号");
            s1.setPhone("010-12345678");
            s1.setBusinessHours("8:00-20:00");
            storeMapper.insert(s1);
            Store s2 = new Store();
            s2.setName("上海浦东店");
            s2.setAddress("上海市浦东新区陆家嘴环路1000号");
            s2.setPhone("021-87654321");
            s2.setBusinessHours("8:00-20:00");
            storeMapper.insert(s2);
        }

        List<Car> cars = List.of(
            car("大众", "帕萨特", "京A12345", "黑色", 5, "AUTO", "汽油", new BigDecimal("299"), "/images/大众帕萨特.jpg"),
            car("大众", "朗逸", "京A12346", "白色", 5, "AUTO", "汽油", new BigDecimal("199"), "/images/大众朗逸.jpg"),
            car("丰田", "凯美瑞", "京A12347", "银色", 5, "AUTO", "汽油", new BigDecimal("299"), "/images/丰田凯美瑞.jpg"),
            car("丰田", "卡罗拉", "京A12348", "白色", 5, "AUTO", "汽油", new BigDecimal("199"), "/images/丰田卡罗拉.jpg"),
            car("本田", "雅阁", "京A12349", "黑色", 5, "AUTO", "汽油", new BigDecimal("299"), "/images/本田雅阁.jpg"),
            car("本田", "思域", "京A12350", "红色", 5, "AUTO", "汽油", new BigDecimal("249"), "/images/本田思域.jpg"),
            car("宝马", "3系", "京A12351", "白色", 5, "AUTO", "汽油", new BigDecimal("499"), "/images/宝马3系.jpg"),
            car("宝马", "5系", "京A12352", "黑色", 5, "AUTO", "汽油", new BigDecimal("699"), "/images/宝马5系.jpg"),
            car("奔驰", "C级", "京A12353", "黑色", 5, "AUTO", "汽油", new BigDecimal("599"), "/images/奔驰C级.jpg"),
            car("奔驰", "E级", "京A12354", "银色", 5, "AUTO", "汽油", new BigDecimal("799"), "/images/奔驰E级.jpg")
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
