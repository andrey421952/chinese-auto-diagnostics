package com.autodiag.model;

import lombok.Data;

@Data
public class VehicleInfoRequest {
    private String inputMethod; // VIN or MANUAL
    private String vin;
    private String brand;
    private String model;
    private String year;
}