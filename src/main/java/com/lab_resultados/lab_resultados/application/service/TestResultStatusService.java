package com.lab_resultados.lab_resultados.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lab_resultados.lab_resultados.application.interfaces.ITestResultStatusService;
import com.lab_resultados.lab_resultados.domain.dataTransferObject.ResultDto;
import com.lab_resultados.lab_resultados.infraestructure.model.ResultStatus;
@Service
public class TestResultStatusService implements ITestResultStatusService {

    @Override
    public ResultDto<List<String>> getAllStatuses() {
        String[] statuses = java.util.Arrays.stream(ResultStatus.values())
                .map(Enum::name)
                .toArray(String[]::new);
        return ResultDto.ok(statuses != null ? List.of(statuses) : List.of());
    }
}
