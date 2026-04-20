package com.autodiag.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class ObdService {

    // В реальном приложении здесь будет подключение к OBD-II адаптеру
    // Сейчас возвращаем заглушки для тестирования

    public CompletableFuture<List<String>> readErrorCodes(String port) {
        return CompletableFuture.supplyAsync(() -> {
            log.info("Reading error codes from OBD-II adapter on port: {}", port);
            // Имитация чтения кодов ошибок
            try {
                Thread.sleep(1000); // Имитация задержки
                return List.of("P0301", "P0420");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return List.of();
            }
        });
    }

    public CompletableFuture<Map<String, Object>> getLiveData(String port) {
        return CompletableFuture.supplyAsync(() -> {
            log.info("Reading live data from OBD-II adapter on port: {}", port);
            // Имитация чтения live данных
            try {
                Thread.sleep(500);
                return Map.of(
                        "rpm", "750",
                        "speed", "0",
                        "coolantTemp", "90",
                        "fuelLevel", "65"
                );
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return Map.of();
            }
        });
    }

    public CompletableFuture<Void> clearErrorCodes(String port) {
        return CompletableFuture.runAsync(() -> {
            log.info("Clearing error codes via OBD-II adapter on port: {}", port);
            try {
                Thread.sleep(500);
                log.info("Error codes cleared successfully");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }
}