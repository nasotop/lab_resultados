package com.lab_resultados.lab_resultados.infraestructure.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TEST_RESULTS")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "ORDER_TEST_ID", nullable = false, unique = true)
    private Long orderTestId;

    @Column(name = "COLLECTED_AT")
    private LocalDateTime collectedAt;

    @Column(name = "PROCESSED_AT")
    private LocalDateTime processedAt;

    @Column(name = "VALUE", precision = 18, scale = 4)
    private BigDecimal value;

    @Column(name = "UNIT")
    private String unit;

    @Column(name = "REFERENCE_RANGE")
    private String referenceRange;

    @Column(name = "INTERPRETATION", columnDefinition = "CLOB")
    private String interpretation;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private ResultStatus status;
}
