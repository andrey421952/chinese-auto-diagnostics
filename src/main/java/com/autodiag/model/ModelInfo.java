package com.autodiag.model;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class ModelInfo {
    private String model;
    private List<String> years;
}