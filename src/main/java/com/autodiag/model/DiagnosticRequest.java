package com.autodiag.model;

import lombok.Data;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class DiagnosticRequest {

    @Size(min = 5, max = 10)
    @Pattern(regexp = "^[PBCU][0-9]{4}$", message = "Invalid OBD-II code format")
    private String errorCode;

    private String brand;
    private String model;
    private String year;
}