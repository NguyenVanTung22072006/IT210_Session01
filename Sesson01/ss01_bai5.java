package org.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
class SystemConfig {
    @Value("Cyber Center - Chi nhánh Hà Nội")
    private String branchName;
    @Value("08:00")
    private String openingHour;
    public void displayConfig() {
        System.out.println("=== HỆ THỐNG QUẢN LÝ & CẢNH BÁO BĂNG THÔNG ===");
        System.out.println("Chi nhánh     : " + branchName);
        System.out.println("Giờ mở cửa    : " + openingHour);
        System.out.println("======================================");
    }
}

@Configuration
@ComponentScan("org.example")
class AppConfig { }

public class ss01_bai5 {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
        SystemConfig config = context.getBean(SystemConfig.class);
        config.displayConfig();
        context.close();
    }
}