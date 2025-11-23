package com.lab_resultados.lab_resultados.domain.mapper;

import java.math.BigDecimal;

import com.lab_resultados.lab_resultados.domain.dataTransferObject.TestResultDto;
import com.lab_resultados.lab_resultados.infraestructure.model.ResultStatus;
import com.lab_resultados.lab_resultados.infraestructure.model.TestResult;

public class TestResultMapper {

    public static TestResultDto ToDto(TestResult entity) {

        return new TestResultDto(
                entity.getId(),
                entity.getOrderTestId(),
                entity.getCollectedAt(),
                entity.getProcessedAt(),
                entity.getValue() != null ? entity.getValue().toString() : null,
                entity.getUnit(),
                entity.getReferenceRange(),
                entity.getInterpretation(),
                entity.getStatus().name());
    }

    public static TestResult ToEntity(TestResultDto dto) {

        TestResult entity = new TestResult();

        entity.setOrderTestId(dto.orderTestId());
        entity.setCollectedAt(dto.collectedAt());
        entity.setProcessedAt(dto.processedAt());

        if (dto.value() != null && !dto.value().isBlank()) {
            entity.setValue(new BigDecimal(dto.value()));
        } else {
            entity.setValue(null);
        }

        entity.setUnit(dto.unit());
        entity.setReferenceRange(dto.referenceRange());
        entity.setInterpretation(dto.interpretation());

        if (dto.status() != null) {
            entity.setStatus(ResultStatus.valueOf(dto.status().toUpperCase()));
        }

        return entity;
    }

    public static TestResult ToEntity(TestResult entity, TestResultDto dto) {

        entity.setOrderTestId(dto.orderTestId());
        entity.setCollectedAt(dto.collectedAt());
        entity.setProcessedAt(dto.processedAt());

        if (dto.value() != null && !dto.value().isBlank()) {
            entity.setValue(new BigDecimal(dto.value()));
        } else {
            entity.setValue(null);
        }

        entity.setUnit(dto.unit());
        entity.setReferenceRange(dto.referenceRange());
        entity.setInterpretation(dto.interpretation());

        if (dto.status() != null) {
            entity.setStatus(ResultStatus.valueOf(dto.status().toUpperCase()));
        }

        return entity;
    }
}
