package com.example.codexedu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.mybatis.spring.annotation.MapperScan;

@MapperScan("com.example.codexedu.mapper")
@EnableAsync
@SpringBootApplication
public class CodexEduApplication {
  public static void main(String[] args) {
    SpringApplication.run(CodexEduApplication.class, args);
  }
}
