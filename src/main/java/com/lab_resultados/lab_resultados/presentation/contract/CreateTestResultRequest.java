package com.lab_resultados.lab_resultados.presentation.contract;

public record CreateTestResultRequest(
    Long orderTestId,
    TestResultPayload data
) {}
