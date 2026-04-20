package com.autodiag.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "error_codes", indexes = {
        @Index(name = "idx_code", columnList = "code"),
        @Index(name = "idx_brand", columnList = "brand")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 10)
    private String code;

    @Column(length = 50)
    private String brand;

    @Column(length = 200)
    private String modelFamily;

    @Column(nullable = false, length = 500)
    private String descriptionRu;

    @Column(length = 1000)
    private String possibleCausesRu;

    @Column(length = 1000)
    private String recommendationsRu;

    @Column(length = 50)
    private String severity;

    @Column(length = 50)
    private String system;
}