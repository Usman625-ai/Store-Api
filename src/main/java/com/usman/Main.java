package com.usman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("""
        \n
        ╔══════════════════════════════════════════════════════╗
        ║     📚 Bookstore API Started Successfully!          ║
        ╠══════════════════════════════════════════════════════╣
        ║  Java Version: 21                                   ║
        ║  Spring Boot: 3.2.x                                 ║
        ║  Started at: %s                      ║
        ║  API Base URL: http://localhost:8080/api/books     ║
        ╚══════════════════════════════════════════════════════╝
        """.formatted(timestamp));
    }
}