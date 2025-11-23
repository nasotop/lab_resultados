package com.lab_resultados.lab_resultados.presentation.mapper;

import java.math.BigDecimal;

import com.lab_resultados.lab_resultados.domain.dataTransferObject.TestResultDto;
import com.lab_resultados.lab_resultados.infraestructure.model.ResultStatus;
import com.lab_resultados.lab_resultados.infraestructure.model.TestResult;
import com.lab_resultados.lab_resultados.presentation.contract.TestResultPayload;

public class TestResultContractMapper {
  public static TestResultPayload toPayload(TestResultDto entity) {
        return new TestResultPayload(
            entity.collectedAt(),
            entity.processedAt(),
            entity.value() != null ? entity.value().toString() : null,
            entity.unit(),
            entity.referenceRange(),
            entity.interpretation(),
            entity.status()
        );
    }

    public static TestResult toEntity(Long orderTestId, TestResultPayload payload) {
        TestResult entity = new TestResult();
        entity.setOrderTestId(orderTestId);
        entity.setCollectedAt(payload.collectedAt());
        entity.setProcessedAt(payload.processedAt());

        if (payload.value() != null && !payload.value().isBlank()) {
            entity.setValue(new BigDecimal(payload.value()));
        }

        entity.setUnit(payload.unit());
        entity.setReferenceRange(payload.referenceRange());
        entity.setInterpretation(payload.interpretation());
        entity.setStatus(ResultStatus.valueOf(payload.status().toUpperCase()));

        return entity;
    }
}
