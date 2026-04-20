package com.autodiag.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.autodiag.repository")
@EnableTransactionManagement
public class DatabaseConfig {
    // Конфигурация базы данных
    // Основные настройки в application.yml
}