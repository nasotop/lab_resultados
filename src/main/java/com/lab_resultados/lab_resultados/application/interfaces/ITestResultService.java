package com.lab_resultados.lab_resultados.application.interfaces;

import java.util.List;

import com.lab_resultados.lab_resultados.domain.dataTransferObject.ResultDto;
import com.lab_resultados.lab_resultados.domain.dataTransferObject.TestResultDto;
import com.lab_resultados.lab_resultados.infraestructure.model.ResultStatus;

public interface ITestResultService {
    ResultDto<TestResultDto> create(TestResultDto dto);

    ResultDto<TestResultDto> getById(Long id);

    ResultDto<List<TestResultDto>> getAll();

    ResultDto<TestResultDto> update(Long id, TestResultDto dto);

    ResultDto<TestResultDto> delete(Long id);
    
    ResultDto<TestResultDto> getByOrderTestId(Long orderTestId);

    ResultDto<List<TestResultDto>> getByStatus(ResultStatus status);

}
