 package com.heritage;

import com.baomidou.mybatisplus.extension.plugins.PaginationInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan("com.heritage.mapper")
@ComponentScan(basePackages = "com.heritage") 
public class HeritageApplication {
    public static void main(String[] args) {
        SpringApplication.run(HeritageApplication.class, args);
    }
     @Bean
     public PaginationInterceptor paginationInterceptor(){
         return new PaginationInterceptor();
     }
 }