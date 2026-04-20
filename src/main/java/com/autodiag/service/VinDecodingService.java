package com.autodiag.service;

import lombok.Builder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
public class VinDecodingService {

    // Полная база VIN префиксов для китайских брендов
    private static final Map<String, String> VIN_PREFIXES = new HashMap<>();

    static {
        // ========== CHERY (Чери) ==========
        VIN_PREFIXES.put("LVV", "CHERY");
        VIN_PREFIXES.put("LVR", "CHERY");
        VIN_PREFIXES.put("LVM", "CHERY");
        VIN_PREFIXES.put("LVT", "CHERY");
        VIN_PREFIXES.put("LVX", "CHERY");
        VIN_PREFIXES.put("LVY", "CHERY");
        VIN_PREFIXES.put("LVZ", "CHERY");

        // ========== GEELY (Джили) ==========
        VIN_PREFIXES.put("L6T", "GEELY");
        VIN_PREFIXES.put("L6L", "GEELY");
        VIN_PREFIXES.put("L6V", "GEELY");
        VIN_PREFIXES.put("LJU", "GEELY");
        VIN_PREFIXES.put("LB3", "GEELY");
        VIN_PREFIXES.put("L6U", "GEELY");
        VIN_PREFIXES.put("L6Y", "GEELY");

        // ========== CHANGAN (Чанган) ==========
        VIN_PREFIXES.put("LS5", "CHANGAN");
        VIN_PREFIXES.put("LS4", "CHANGAN");
        VIN_PREFIXES.put("LSC", "CHANGAN");
        VIN_PREFIXES.put("LSA", "CHANGAN");
        VIN_PREFIXES.put("LSG", "CHANGAN");
        VIN_PREFIXES.put("LSH", "CHANGAN");

        // ========== HAVAL / GREAT WALL (Хавейл / Грейт Вол) ==========
        VIN_PREFIXES.put("LGW", "HAVAL");
        VIN_PREFIXES.put("LHA", "GWM");
        VIN_PREFIXES.put("LG3", "GWM");
        VIN_PREFIXES.put("LHW", "HAVAL");
        VIN_PREFIXES.put("LG0", "GWM");
        VIN_PREFIXES.put("LGH", "HAVAL");
        VIN_PREFIXES.put("LGW", "GWM");

        // ========== BYD (БИД) ==========
        VIN_PREFIXES.put("LC0", "BYD");
        VIN_PREFIXES.put("LGX", "BYD");
        VIN_PREFIXES.put("LVS", "BYD");
        VIN_PREFIXES.put("LC1", "BYD");
        VIN_PREFIXES.put("LC2", "BYD");
        VIN_PREFIXES.put("LC3", "BYD");
        VIN_PREFIXES.put("LGZ", "BYD");

        // ========== BAIC (БАИК) ==========
        VIN_PREFIXES.put("LNB", "BAIC");
        VIN_PREFIXES.put("LJD", "BAIC");
        VIN_PREFIXES.put("LKC", "BAIC");
        VIN_PREFIXES.put("LHB", "BAIC");
        VIN_PREFIXES.put("LBE", "BAIC");

        // ========== DFM / DONGFENG (Донгфенг) ==========
        VIN_PREFIXES.put("LGJ", "DFM");
        VIN_PREFIXES.put("LGA", "DFM");
        VIN_PREFIXES.put("LGB", "DFM");
        VIN_PREFIXES.put("LGC", "DFM");
        VIN_PREFIXES.put("LGD", "DFM");
        VIN_PREFIXES.put("LGE", "DFM");
        VIN_PREFIXES.put("LGF", "DFM");

        // ========== FAW (ФАВ) ==========
        VIN_PREFIXES.put("LFP", "FAW");
        VIN_PREFIXES.put("LFB", "FAW");
        VIN_PREFIXES.put("LFC", "FAW");
        VIN_PREFIXES.put("LFV", "FAW");
        VIN_PREFIXES.put("LFW", "FAW");
        VIN_PREFIXES.put("LFX", "FAW");

        // ========== NIO (Нио) ==========
        VIN_PREFIXES.put("LJ1", "NIO");
        VIN_PREFIXES.put("HNB", "NIO");
        VIN_PREFIXES.put("LJN", "NIO");

        // ========== XPENG (Ксяпенг) ==========
        VIN_PREFIXES.put("LMG", "XPENG");
        VIN_PREFIXES.put("L1N", "XPENG");
        VIN_PREFIXES.put("LNP", "XPENG");

        // ========== LI AUTO (Ли Авто) ==========
        VIN_PREFIXES.put("HL3", "LI AUTO");
        VIN_PREFIXES.put("LNA", "LI AUTO");
        VIN_PREFIXES.put("LNB", "LI AUTO");

        // ========== ZEEKR (Зикр) ==========
        VIN_PREFIXES.put("L6T", "ZEEKR");
        VIN_PREFIXES.put("L6L", "ZEEKR");
        VIN_PREFIXES.put("L6K", "ZEEKR");

        // ========== WULING (Вулинг) ==========
        VIN_PREFIXES.put("LZW", "WULING");
        VIN_PREFIXES.put("LZP", "WULING");
        VIN_PREFIXES.put("LZ0", "WULING");

        // ========== MG (Эм Джи) ==========
        VIN_PREFIXES.put("LSJ", "MG");
        VIN_PREFIXES.put("LSK", "MG");
        VIN_PREFIXES.put("LSL", "MG");

        // ========== LIFAN (Лифан) ==========
        VIN_PREFIXES.put("LLV", "LIFAN");
        VIN_PREFIXES.put("LZ0", "LIFAN");
        VIN_PREFIXES.put("LZ1", "LIFAN");

        // ========== OMODA (Омода) ==========
        VIN_PREFIXES.put("LVV", "OMODA");
        VIN_PREFIXES.put("LVS", "OMODA");

        // ========== JAECOO (Джико) ==========
        VIN_PREFIXES.put("LVV", "JAECOO");
        VIN_PREFIXES.put("LVS", "JAECOO");

        // ========== JETOUR (Джетур) ==========
        VIN_PREFIXES.put("LVT", "JETOUR");
        VIN_PREFIXES.put("LVU", "JETOUR");

        // ========== EXEED (Эксид) ==========
        VIN_PREFIXES.put("LVX", "EXEED");
        VIN_PREFIXES.put("LVY", "EXEED");

        // ========== TANK (Танк) ==========
        VIN_PREFIXES.put("LGW", "TANK");
        VIN_PREFIXES.put("LG0", "TANK");
        VIN_PREFIXES.put("LG1", "TANK");

        // ========== VOYAH (Воях) ==========
        VIN_PREFIXES.put("LDP", "VOYAH");
        VIN_PREFIXES.put("LDQ", "VOYAH");
    }

    // Карта года выпуска по 10-му символу VIN
    private static final Map<Character, String> YEAR_MAP = new HashMap<>();

    static {
        YEAR_MAP.put('R', "2024");
        YEAR_MAP.put('P', "2023");
        YEAR_MAP.put('N', "2022");
        YEAR_MAP.put('M', "2021");
        YEAR_MAP.put('L', "2020");
        YEAR_MAP.put('K', "2019");
        YEAR_MAP.put('J', "2018");
        YEAR_MAP.put('H', "2017");
        YEAR_MAP.put('G', "2016");
        YEAR_MAP.put('F', "2015");
        YEAR_MAP.put('E', "2014");
        YEAR_MAP.put('D', "2013");
        YEAR_MAP.put('C', "2012");
        YEAR_MAP.put('B', "2011");
        YEAR_MAP.put('A', "2010");
        // Цифры для более новых автомобилей
        YEAR_MAP.put('0', "2010");
        YEAR_MAP.put('1', "2011");
        YEAR_MAP.put('2', "2012");
        YEAR_MAP.put('3', "2013");
        YEAR_MAP.put('4', "2014");
        YEAR_MAP.put('5', "2015");
        YEAR_MAP.put('6', "2016");
        YEAR_MAP.put('7', "2017");
        YEAR_MAP.put('8', "2018");
        YEAR_MAP.put('9', "2019");
    }

    public Optional<VehicleInfo> decodeVin(String vin) {
        if (vin == null || vin.length() != 17) {
            log.warn("Invalid VIN length: {}", vin != null ? vin.length() : "null");
            return Optional.empty();
        }

        log.info("Decoding VIN: {}", vin);

        String brand = detectBrand(vin);
        String year = extractYear(vin);

        if (brand != null) {
            VehicleInfo info = VehicleInfo.builder()
                    .make(brand)
                    .modelYear(year)
                    .vin(vin)
                    .build();
            log.info("Decoded VIN: {} -> Brand: {}, Year: {}", vin, brand, year);
            return Optional.of(info);
        }

        // Если бренд не определен по префиксу, пробуем определить по первому символу
        String firstChar = vin.substring(0, 1);
        String defaultBrand = switch (firstChar) {
            case "L" -> "CHERY";  // Китайские автомобили обычно начинаются с L
            case "M" -> "GEELY";
            case "N" -> "CHANGAN";
            case "H" -> "HAVAL";
            case "W" -> "GWM";
            default -> null;
        };

        if (defaultBrand != null) {
            log.info("Brand determined by first character: {} -> {}", firstChar, defaultBrand);
            VehicleInfo info = VehicleInfo.builder()
                    .make(defaultBrand)
                    .modelYear(year)
                    .vin(vin)
                    .build();
            return Optional.of(info);
        }

        log.warn("Brand not found for VIN: {}", vin);
        return Optional.empty();
    }

    private String detectBrand(String vin) {
        // Проверяем префиксы от длинных к коротким
        for (int length = 4; length >= 2; length--) {
            if (vin.length() >= length) {
                String prefix = vin.substring(0, length);
                if (VIN_PREFIXES.containsKey(prefix)) {
                    return VIN_PREFIXES.get(prefix);
                }
            }
        }
        return null;
    }

    private String extractYear(String vin) {
        if (vin.length() >= 10) {
            char yearChar = vin.charAt(9);
            String year = YEAR_MAP.get(yearChar);
            if (year != null) {
                return year;
            }
        }
        return "UNKNOWN";
    }

    @Builder
    @Data
    public static class VehicleInfo {
        private String make;
        private String model;
        private String modelYear;
        private String vin;
    }
}