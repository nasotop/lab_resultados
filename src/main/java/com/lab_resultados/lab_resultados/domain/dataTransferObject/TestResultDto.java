package com.lab_resultados.lab_resultados.domain.dataTransferObject;

import java.time.LocalDateTime;


public record TestResultDto(
    Long orderTestId,
    Long id,
    LocalDateTime collectedAt,
    LocalDateTime processedAt,
    String value,
    String unit,
    String referenceRange,
    String interpretation,
    String status
) {}