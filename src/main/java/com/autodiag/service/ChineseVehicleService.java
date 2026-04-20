package com.autodiag.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ChineseVehicleService {

    private final Map<String, String> brandNames = new LinkedHashMap<>();

    public ChineseVehicleService() {
        brandNames.put("CHERY", "Chery (Чери)");
        brandNames.put("OMODA", "Omoda (Омода)");
        brandNames.put("JAECOO", "Jaecoo (Джико)");
        brandNames.put("CHANGAN", "Changan (Чанган)");
        brandNames.put("GEELY", "Geely (Джили)");
        brandNames.put("HAVAL", "Haval (Хавейл)");
        brandNames.put("GWM", "GWM (Грейт Вол)");
        brandNames.put("TANK", "Tank (Танк)");
        brandNames.put("JETOUR", "Jetour (Джетур)");
        brandNames.put("EXEED", "Exeed (Эксид)");
        brandNames.put("DFM", "DFM (Донгфенг)");
        brandNames.put("FAW", "FAW (ФАВ)");
        brandNames.put("BAIC", "BAIC (БАИК)");
        brandNames.put("VOYAH", "Voyah (Воях)");
        brandNames.put("LIFAN", "Lifan (Лифан)");
        brandNames.put("BYD", "BYD (БИД)");
        brandNames.put("NIO", "NIO (Нио)");
        brandNames.put("XPENG", "XPENG (Ксяпенг)");
        brandNames.put("LI AUTO", "Li Auto (Ли Авто)");
        brandNames.put("ZEEKR", "Zeekr (Зикр)");
        brandNames.put("WULING", "Wuling (Вулинг)");
        brandNames.put("MG", "MG (Эм Джи)");
    }

    public List<Map.Entry<String, String>> getAllBrands() {
        return new ArrayList<>(brandNames.entrySet());
    }

    public Map<String, List<String>> getModelsByBrand() {
        Map<String, List<String>> models = new LinkedHashMap<>();
        models.put("CHERY", Arrays.asList("Tiggo 2", "Tiggo 4", "Tiggo 7", "Tiggo 8", "Arrizo 8"));
        models.put("OMODA", Arrays.asList("C5", "S5", "E5"));
        models.put("JAECOO", Arrays.asList("J7", "J8"));
        models.put("CHANGAN", Arrays.asList("CS35 Plus", "CS55 Plus", "CS75 Plus", "UNI-T", "UNI-K"));
        models.put("GEELY", Arrays.asList("Coolray", "Atlas Pro", "Tugella", "Monjaro", "Emgrand"));
        models.put("HAVAL", Arrays.asList("Jolion", "F7", "F7x", "H9", "Dargo", "M6"));
        models.put("GWM", Arrays.asList("Poer", "Tank 300", "Tank 500"));
        models.put("TANK", Arrays.asList("Tank 300", "Tank 500"));
        models.put("JETOUR", Arrays.asList("X70 Plus", "X90 Plus", "Dashing"));
        models.put("EXEED", Arrays.asList("LX", "TXL", "VX"));
        models.put("DFM", Arrays.asList("ix5", "ix7", "580"));
        models.put("FAW", Arrays.asList("Bestune T77", "Bestune T99"));
        models.put("BAIC", Arrays.asList("X35", "X55", "U5 Plus"));
        models.put("VOYAH", Arrays.asList("Free", "Dream", "Passion"));
        models.put("LIFAN", Arrays.asList("X60", "X70", "Solano"));
        models.put("BYD", Arrays.asList("Tang", "Qin", "Han", "Song", "Atto 3", "Dolphin", "Seal"));
        models.put("NIO", Arrays.asList("ES6", "ES8", "ET5", "ET7"));
        models.put("XPENG", Arrays.asList("G3", "P7", "G9"));
        models.put("LI AUTO", Arrays.asList("L8", "L9", "ONE"));
        models.put("ZEEKR", Arrays.asList("001", "009", "X"));
        models.put("WULING", Arrays.asList("Hongguang Mini EV", "Almaz"));
        models.put("MG", Arrays.asList("ZS", "HS", "RX5", "MG5"));
        return models;
    }

    public List<String> getYears() {
        int currentYear = java.time.Year.now().getValue();
        List<String> years = new ArrayList<>();
        for (int year = currentYear; year >= 2015; year--) {
            years.add(String.valueOf(year));
        }
        return years;
    }
}