package com.techmatrix18;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

/**
 * Main
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 14.08.2026
 */

@SpringBootApplication
@ComponentScan(
        basePackages = "com.techmatrix18",
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.techmatrix18\\.user_photo\\..*"
        )
)
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Moto Trip Dates world!");
        SpringApplication.run(Main.class, args);
    }
}

