package com.autodiag.model;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class DiagnosticResponse {
    private String errorCode;
    private String brand;
    private String model;
    private String year;
    private String description;
    private String possibleCauses;
    private String recommendations;
    private String severity;
    private LocalDateTime timestamp;
    private boolean isGenericCode;
    private String additionalNotes;
}