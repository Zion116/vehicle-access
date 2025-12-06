package com.vehicle;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.vehicle.mapper")
public class VehicleAccessApplication {

    public static void main(String[] args) {
        SpringApplication.run(VehicleAccessApplication.class, args);
    }

}
