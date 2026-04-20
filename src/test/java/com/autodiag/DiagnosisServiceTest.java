package com.autodiag;

import com.autodiag.model.DiagnosticRequest;
import com.autodiag.model.DiagnosticResponse;
import com.autodiag.model.ErrorCode;
import com.autodiag.repository.ErrorCodeRepository;
import com.autodiag.service.DiagnosisService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DiagnosisServiceTest {

    @Mock
    private ErrorCodeRepository errorCodeRepository;

    @InjectMocks
    private DiagnosisService diagnosisService;

    private DiagnosticRequest request;
    private ErrorCode havalCode;
    private ErrorCode genericCode;

    @BeforeEach
    void setUp() {
        request = new DiagnosticRequest();
        request.setErrorCode("P0301");
        request.setBrand("HAVAL");
        request.setModel("Jolion");
        request.setYear("2023");

        havalCode = new ErrorCode();
        havalCode.setCode("P0301");
        havalCode.setBrand("HAVAL");
        havalCode.setModelFamily("Jolion,F7,H6");
        havalCode.setDescriptionRu("Пропуски зажигания в цилиндре 1");
        havalCode.setPossibleCausesRu("• Неисправная свеча в цилиндре 1\n• Неисправная катушка в цилиндре 1");
        havalCode.setRecommendationsRu("• Поменяйте свечу с другим цилиндром\n• Поменяйте катушку");
        havalCode.setSeverity("HIGH");
        havalCode.setSystem("Engine");

        genericCode = new ErrorCode();
        genericCode.setCode("P0301");
        genericCode.setBrand(null);
        genericCode.setDescriptionRu("Общие пропуски зажигания в цилиндре 1");
        genericCode.setPossibleCausesRu("• Общие причины");
        genericCode.setRecommendationsRu("• Общие рекомендации");
        genericCode.setSeverity("HIGH");
    }

    @Test
    void testDiagnoseWithSpecificBrandCode() {
        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", "HAVAL"))
                .thenReturn(Optional.of(havalCode));
        when(errorCodeRepository.findByCodeAndBrandIsNull("P0301"))
                .thenReturn(Optional.of(genericCode));

        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response);
        assertEquals("P0301", response.getErrorCode());
        assertEquals("HAVAL", response.getBrand());
        assertEquals("Jolion", response.getModel());
        assertEquals("2023", response.getYear());
        assertEquals("Пропуски зажигания в цилиндре 1", response.getDescription());
        assertFalse(response.isGenericCode());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void testDiagnoseWithGenericCodeOnly() {
        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", "HAVAL"))
                .thenReturn(Optional.empty());
        when(errorCodeRepository.findByCodeAndBrandIsNull("P0301"))
                .thenReturn(Optional.of(genericCode));

        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response);
        assertEquals("P0301", response.getErrorCode());
        assertEquals("Общие пропуски зажигания в цилиндре 1", response.getDescription());
        assertTrue(response.isGenericCode());
    }

    @Test
    void testDiagnoseWithUnknownCode() {
        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P9999", "HAVAL"))
                .thenReturn(Optional.empty());
        when(errorCodeRepository.findByCodeAndBrandIsNull("P9999"))
                .thenReturn(Optional.empty());

        request.setErrorCode("P9999");
        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response);
        assertEquals("P9999", response.getErrorCode());
        assertTrue(response.getDescription().contains("Неизвестный код ошибки"));
        assertEquals("UNKNOWN", response.getSeverity());
    }

    @Test
    void testDiagnoseWithNullBrand() {
        request.setBrand(null);

        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", null))
                .thenReturn(Optional.empty());
        when(errorCodeRepository.findByCodeAndBrandIsNull("P0301"))
                .thenReturn(Optional.of(genericCode));

        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response);
        assertEquals("P0301", response.getErrorCode());
        assertTrue(response.isGenericCode());
    }

    @Test
    void testSeverityFormatting() {
        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", "HAVAL"))
                .thenReturn(Optional.of(havalCode));
        when(errorCodeRepository.findByCodeAndBrandIsNull("P0301"))
                .thenReturn(Optional.of(genericCode));

        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response.getSeverity());
        assertTrue(response.getSeverity().contains("ВЫСОКИЙ"));
    }

    @Test
    void testResponseHasTimestamp() {
        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", "HAVAL"))
                .thenReturn(Optional.of(havalCode));

        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response.getTimestamp());
    }

    @Test
    void testAdditionalNotesForSpecificCode() {
        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", "HAVAL"))
                .thenReturn(Optional.of(havalCode));

        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response.getAdditionalNotes());
        assertTrue(response.getAdditionalNotes().contains("HAVAL"));
    }

    @Test
    void testAdditionalNotesForGenericCode() {
        when(errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", "HAVAL"))
                .thenReturn(Optional.empty());
        when(errorCodeRepository.findByCodeAndBrandIsNull("P0301"))
                .thenReturn(Optional.of(genericCode));

        DiagnosticResponse response = diagnosisService.diagnose(request);

        assertNotNull(response.getAdditionalNotes());
        assertTrue(response.getAdditionalNotes().contains("общий код"));
    }
}