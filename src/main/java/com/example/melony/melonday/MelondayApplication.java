package com.example.melony.melonday;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
@MapperScan("com.example.melony.melonday.mapper")
public class MelondayApplication {
    public static void main(String[] args) {
        SpringApplication.run(MelondayApplication.class, args);
    }

}
