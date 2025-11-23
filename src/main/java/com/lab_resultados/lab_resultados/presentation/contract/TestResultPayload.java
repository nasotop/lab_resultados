package com.lab_resultados.lab_resultados.presentation.contract;

import java.time.LocalDateTime;

public record TestResultPayload(
    LocalDateTime collectedAt,
    LocalDateTime processedAt,
    String value,
    String unit,
    String referenceRange,
    String interpretation,
    String status
) {}