package com.example.codexedu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@MapperScan("com.example.codexedu.mapper")
@EnableAsync
@EnableScheduling
@SpringBootApplication
public class CodexEduApplication {
  public static void main(String[] args) {
    SpringApplication.run(CodexEduApplication.class, args);
  }
}
