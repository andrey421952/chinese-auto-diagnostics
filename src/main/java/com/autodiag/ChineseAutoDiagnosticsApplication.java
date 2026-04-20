package com.autodiag;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChineseAutoDiagnosticsApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChineseAutoDiagnosticsApplication.class, args);
        System.out.println("\n=========================================");
        System.out.println("🚗 Chinese Auto Diagnostics Started!");
        System.out.println("📱 Web Interface: http://localhost:8080");
        System.out.println("🌐 Languages: English / Русский");
        System.out.println("🔧 Supported: Chery, Omoda, Jaecoo, Changan, Geely, Haval, GWM, Tank, Jetour, Exeed, DFM, FAW, BAIC, Voyah, Lifan, BYD, NIO, XPENG");
        System.out.println("=========================================\n");
    }
}