package com.autodiag.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
public class VinDecodingService {

    // База VIN префиксов для китайских брендов
    private static final Map<String, String> VIN_PREFIXES = new HashMap<>();

    static {
        VIN_PREFIXES.put("L", "CHERY");
        VIN_PREFIXES.put("L6", "GEELY");
        VIN_PREFIXES.put("L5", "CHANGAN");
        VIN_PREFIXES.put("LGW", "HAVAL");
        VIN_PREFIXES.put("LHA", "GWM");
        VIN_PREFIXES.put("LJD", "BAIC");
        VIN_PREFIXES.put("LJU", "DFM");
        VIN_PREFIXES.put("LNB", "FAW");
        VIN_PREFIXES.put("L6T", "GEELY");
        VIN_PREFIXES.put("LVR", "CHERY");
        VIN_PREFIXES.put("LVV", "CHERY");
        VIN_PREFIXES.put("LVS", "BYD");
        VIN_PREFIXES.put("LZW", "WULING");
        VIN_PREFIXES.put("LSJ", "MG");
    }

    public Optional<VehicleInfo> decodeVin(String vin) {
        if (vin == null || vin.length() != 17) {
            log.warn("Invalid VIN length: {}", vin != null ? vin.length() : "null");
            return Optional.empty();
        }

        log.info("Decoding VIN: {}", vin);

        String brand = detectBrand(vin);
        String year = extractYear(vin);
        String model = extractModel(vin);

        if (brand != null) {
            VehicleInfo info = VehicleInfo.builder()
                    .make(brand)
                    .model(model)
                    .modelYear(year)
                    .vin(vin)
                    .build();
            log.info("Decoded VIN: {} -> Brand: {}, Year: {}", vin, brand, year);
            return Optional.of(info);
        }

        log.warn("Brand not found for VIN: {}", vin);
        return Optional.empty();
    }

    private String detectBrand(String vin) {
        // Проверка по префиксам
        for (Map.Entry<String, String> entry : VIN_PREFIXES.entrySet()) {
            if (vin.startsWith(entry.getKey())) {
                return entry.getValue();
            }
        }

        // По первому символу (общие случаи)
        String firstChar = vin.substring(0, 1);
        return switch (firstChar) {
            case "L" -> "CHERY";
            case "M" -> "GEELY";
            case "N" -> "CHANGAN";
            case "H" -> "HAVAL";
            default -> null;
        };
    }

    private String extractYear(String vin) {
        // 10-й символ VIN указывает на год
        if (vin.length() >= 10) {
            char yearChar = vin.charAt(9);
            return decodeYearChar(yearChar);
        }
        return "UNKNOWN";
    }

    private String decodeYearChar(char yearChar) {
        return switch (yearChar) {
            case 'R' -> "2024";
            case 'P' -> "2023";
            case 'N' -> "2022";
            case 'M' -> "2021";
            case 'L' -> "2020";
            case 'K' -> "2019";
            case 'J' -> "2018";
            case 'H' -> "2017";
            case 'G' -> "2016";
            case 'F' -> "2015";
            default -> "UNKNOWN";
        };
    }

    private String extractModel(String vin) {
        // Упрощенное определение модели по VIN
        // В реальном приложении здесь был бы запрос к API
        return "UNKNOWN";
    }

    @lombok.Builder
    @lombok.Data
    public static class VehicleInfo {
        private String make;
        private String model;
        private String modelYear;
        private String vin;
    }
}