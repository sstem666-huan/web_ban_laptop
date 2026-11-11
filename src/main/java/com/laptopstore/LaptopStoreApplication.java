package com.laptopstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LaptopStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(LaptopStoreApplication.class, args);
        
        // Thêm đoạn này để in ra đường link trên Terminal
        //./mvnw spring-boot:run - khởi động chương trình
        System.out.println("\n----------------------------------------------------------");
        System.out.println("\tỨng dụng đã chạy! Click vào đây: http://localhost:8080");
        System.out.println("----------------------------------------------------------\n");
    }
}