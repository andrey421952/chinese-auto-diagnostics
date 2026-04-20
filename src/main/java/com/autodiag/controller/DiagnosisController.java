package com.autodiag.controller;

import com.autodiag.model.*;
import com.autodiag.service.DiagnosisService;
import com.autodiag.service.ChineseVehicleService;
import com.autodiag.service.VinDecodingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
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

        if (vin == null || vin.length() != 17) {
            response.put("success", "false");
            response.put("message", "VIN должен содержать 17 символов");
            return response;
        }

        var vehicleInfo = vinDecodingService.decodeVin(vin);
        if (vehicleInfo.isPresent()) {
            response.put("success", "true");
            response.put("brand", vehicleInfo.get().getMake());
            response.put("year", vehicleInfo.get().getModelYear());
            response.put("model", vehicleInfo.get().getModel() != null ? vehicleInfo.get().getModel() : "");
        } else {
            response.put("success", "false");
            response.put("message", "VIN не распознан. Проверьте правильность ввода.");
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

        DiagnosticRequest request = new DiagnosticRequest();
        request.setErrorCode(errorCode);

        if ("VIN".equals(inputMethod) && vin != null && !vin.isEmpty()) {
            // Если ввели VIN, пытаемся получить марку и год
            var vehicleInfo = vinDecodingService.decodeVin(vin);
            if (vehicleInfo.isPresent()) {
                request.setBrand(vehicleInfo.get().getMake());
                request.setYear(vehicleInfo.get().getModelYear());
            }
            request.setModel(""); // Модель из VIN не определяем
        } else {
            // Ручной ввод
            request.setBrand(brand);
            request.setModel(model);
            request.setYear(year);
        }

        DiagnosticResponse response = diagnosisService.diagnose(request);

        modelAttr.addAttribute("diagnosis", response);
        modelAttr.addAttribute("errorCode", errorCode);
        modelAttr.addAttribute("inputMethod", inputMethod);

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
}