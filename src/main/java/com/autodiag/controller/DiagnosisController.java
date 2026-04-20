package com.autodiag.controller;

import com.autodiag.model.*;
import com.autodiag.service.DiagnosisService;
import com.autodiag.service.ChineseVehicleService;
import com.autodiag.service.VinDecodingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
@Slf4j
public class DiagnosisController {

    private final DiagnosisService diagnosisService;
    private final ChineseVehicleService vehicleService;
    private final VinDecodingService vinDecodingService;

    @GetMapping
    public String home(Model model) {
        model.addAttribute("brands", vehicleService.getAllBrands());
        model.addAttribute("years", vehicleService.getYears());
        model.addAttribute("vehicleRequest", new VehicleInfoRequest());
        return "index";
    }

    @GetMapping("/api/models")
    @ResponseBody
    public Map<String, List<String>> getModels(@RequestParam String brand) {
        Map<String, List<String>> response = new HashMap<>();
        List<String> models = vehicleService.getModelsByBrand().getOrDefault(brand.toUpperCase(), new ArrayList<>());
        response.put("models", models);
        return response;
    }

    @PostMapping("/api/decode-vin")
    @ResponseBody
    public Map<String, String> decodeVin(@RequestBody Map<String, String> request) {
        String vin = request.get("vin");
        Map<String, String> response = new HashMap<>();

        log.info("Decoding VIN request: {}", vin);

        // Проверка VIN
        if (vin == null || vin.isEmpty()) {
            response.put("success", "false");
            response.put("message", "VIN не может быть пустым");
            return response;
        }

        if (vin.length() != 17) {
            response.put("success", "false");
            response.put("message", "VIN должен содержать 17 символов. Сейчас: " + vin.length());
            return response;
        }

        // Проверка на допустимые символы
        if (!vin.matches("[A-HJ-NPR-Z0-9]{17}")) {
            response.put("success", "false");
            response.put("message", "VIN содержит недопустимые символы. Разрешены: цифры и заглавные буквы (кроме I, O, Q)");
            return response;
        }

        // Декодирование VIN
        Optional<VinDecodingService.VehicleInfo> vehicleInfo = vinDecodingService.decodeVin(vin);

        if (vehicleInfo.isPresent()) {
            VinDecodingService.VehicleInfo info = vehicleInfo.get();
            response.put("success", "true");
            response.put("brand", info.getMake() != null ? info.getMake() : "Не определена");
            response.put("year", info.getModelYear() != null ? info.getModelYear() : "Не определен");
            response.put("model", info.getModel() != null ? info.getModel() : "");
            response.put("vin", vin);
            log.info("VIN decoded successfully: brand={}, year={}", info.getMake(), info.getModelYear());
        } else {
            response.put("success", "false");
            response.put("message", "VIN не распознан. Убедитесь, что VIN принадлежит китайскому автомобилю (Chery, Geely, Haval, Changan, BYD и др.)");
            log.warn("VIN decoding failed for: {}", vin);
        }

        return response;
    }

    @PostMapping("/diagnose")
    public String diagnose(@RequestParam String inputMethod,
                           @RequestParam String errorCode,
                           @RequestParam(required = false) String vin,
                           @RequestParam(required = false) String brand,
                           @RequestParam(required = false) String model,
                           @RequestParam(required = false) String year,
                           Model modelAttr) {

        log.info("Diagnose request: inputMethod={}, errorCode={}, vin={}, brand={}, model={}, year={}",
                inputMethod, errorCode, vin, brand, model, year);

        DiagnosticRequest request = new DiagnosticRequest();
        request.setErrorCode(errorCode);

        if ("VIN".equals(inputMethod) && vin != null && !vin.isEmpty()) {
            // Если ввели VIN, пытаемся получить марку и год
            Optional<VinDecodingService.VehicleInfo> vehicleInfo = vinDecodingService.decodeVin(vin);
            if (vehicleInfo.isPresent()) {
                request.setBrand(vehicleInfo.get().getMake());
                request.setYear(vehicleInfo.get().getModelYear());
                log.info("VIN decoded: brand={}, year={}", vehicleInfo.get().getMake(), vehicleInfo.get().getModelYear());
            } else {
                log.warn("Could not decode VIN: {}", vin);
            }
            request.setModel("");
        } else {
            // Ручной ввод
            request.setBrand(brand);
            request.setModel(model != null ? model : "");
            request.setYear(year);
        }

        DiagnosticResponse response = diagnosisService.diagnose(request);

        modelAttr.addAttribute("diagnosis", response);
        modelAttr.addAttribute("errorCode", errorCode);
        modelAttr.addAttribute("inputMethod", inputMethod);
        modelAttr.addAttribute("enteredVin", vin);

        return "result";
    }

    @GetMapping("/api/brands")
    @ResponseBody
    public List<Map<String, String>> getBrands() {
        List<Map<String, String>> result = new ArrayList<>();
        for (Map.Entry<String, String> entry : vehicleService.getAllBrands()) {
            Map<String, String> brand = new HashMap<>();
            brand.put("code", entry.getKey());
            brand.put("name", entry.getValue());
            result.add(brand);
        }
        return result;
    }

    @GetMapping("/api/vin-info")
    @ResponseBody
    public Map<String, String> getVinInfo(@RequestParam String vin) {
        Map<String, String> response = new HashMap<>();

        Optional<VinDecodingService.VehicleInfo> vehicleInfo = vinDecodingService.decodeVin(vin);

        if (vehicleInfo.isPresent()) {
            response.put("success", "true");
            response.put("brand", vehicleInfo.get().getMake());
            response.put("year", vehicleInfo.get().getModelYear());
        } else {
            response.put("success", "false");
            response.put("message", "VIN не распознан");
        }

        return response;
    }
}