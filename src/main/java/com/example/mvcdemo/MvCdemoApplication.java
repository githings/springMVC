package com.example.mvcdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan // 서블링 자동 등록
@SpringBootApplication
public class MvCdemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(MvCdemoApplication.class, args);
    }

}
