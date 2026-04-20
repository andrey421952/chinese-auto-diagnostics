package com.autodiag.service;

import com.autodiag.model.DiagnosticRequest;
import com.autodiag.model.DiagnosticResponse;
import com.autodiag.model.ErrorCode;
import com.autodiag.repository.ErrorCodeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class DiagnosisService {

    private final ErrorCodeRepository errorCodeRepository;

    public DiagnosticResponse diagnose(DiagnosticRequest request) {
        String brand = request.getBrand() != null ? request.getBrand().toUpperCase() : null;
        String errorCode = request.getErrorCode().toUpperCase();

        log.info("Diagnosing code: {} for brand: {}", errorCode, brand);

        ErrorCode matchedCode = null;

        // Сначала ищем специфичный код для бренда
        if (brand != null) {
            Optional<ErrorCode> specificCode = errorCodeRepository
                    .findByCodeAndBrandIgnoreCase(errorCode, brand);
            if (specificCode.isPresent()) {
                matchedCode = specificCode.get();
                log.info("Found brand-specific code for {}", brand);
            }
        }

        // Если не нашли, ищем общий код
        if (matchedCode == null) {
            Optional<ErrorCode> genericCode = errorCodeRepository
                    .findByCodeAndBrandIsNull(errorCode);
            if (genericCode.isPresent()) {
                matchedCode = genericCode.get();
                log.info("Found generic code");
            }
        }

        return buildResponse(request, matchedCode, brand);
    }

    private DiagnosticResponse buildResponse(DiagnosticRequest request, ErrorCode errorCode, String brand) {
        DiagnosticResponse.DiagnosticResponseBuilder builder = DiagnosticResponse.builder()
                .errorCode(request.getErrorCode())
                .brand(brand != null ? brand : "GENERIC")
                .model(request.getModel())
                .year(request.getYear())
                .timestamp(LocalDateTime.now())
                .isGenericCode(errorCode == null || errorCode.getBrand() == null);

        if (errorCode == null) {
            return builder
                    .description("❌ Неизвестный код ошибки: " + request.getErrorCode())
                    .possibleCauses("• Код не найден в базе данных\n• Возможно, специфичный код производителя\n• Может быть новым кодом")
                    .recommendations("• Проверьте правильность кода\n• Посмотрите списки кодов производителя\n• Обратитесь к сервисной документации")
                    .severity("UNKNOWN")
                    .additionalNotes("Возможно, это специфичный код производителя, еще не добавленный в базу.")
                    .build();
        }

        return builder
                .description(errorCode.getDescriptionRu())
                .possibleCauses(errorCode.getPossibleCausesRu() != null ? errorCode.getPossibleCausesRu() : "Информация отсутствует")
                .recommendations(errorCode.getRecommendationsRu() != null ? errorCode.getRecommendationsRu() : "Информация отсутствует")
                .severity(formatSeverity(errorCode.getSeverity()))
                .additionalNotes(getAdditionalNotes(errorCode))
                .build();
    }

    private String formatSeverity(String severity) {
        if (severity == null) return "UNKNOWN";
        return switch (severity.toUpperCase()) {
            case "LOW" -> "🟢 НИЗКИЙ - Можно продолжать движение";
            case "MEDIUM" -> "🟡 СРЕДНИЙ - Требует внимания";
            case "HIGH" -> "🟠 ВЫСОКИЙ - Устранить как можно скорее";
            case "CRITICAL" -> "🔴 КРИТИЧЕСКИЙ - Немедленно остановиться!";
            default -> severity;
        };
    }

    private String getAdditionalNotes(ErrorCode errorCode) {
        if (errorCode.getBrand() == null) {
            return "ℹ️ Это общий код OBD-II. Для более точной диагностики укажите марку автомобиля.";
        }
        return "✓ Код производителя " + errorCode.getBrand() + ". Диагностика специфична для этой марки.\n" +
                "✓ Система: " + (errorCode.getSystem() != null ? errorCode.getSystem() : "Engine") + "\n" +
                "✓ Модели: " + (errorCode.getModelFamily() != null ? errorCode.getModelFamily() : "Все модели");
    }
}