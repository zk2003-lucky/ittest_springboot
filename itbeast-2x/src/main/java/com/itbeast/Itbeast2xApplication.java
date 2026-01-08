package com.itbeast;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan({"com.itbeast.dao"})
public class Itbeast2xApplication {

    public static void main(String[] args) {
        SpringApplication.run(Itbeast2xApplication.class, args);
    }

}
