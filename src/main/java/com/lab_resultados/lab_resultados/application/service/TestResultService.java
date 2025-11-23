package com.lab_resultados.lab_resultados.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lab_resultados.lab_resultados.application.interfaces.ITestResultService;
import com.lab_resultados.lab_resultados.domain.dataTransferObject.ResultDto;
import com.lab_resultados.lab_resultados.domain.dataTransferObject.TestResultDto;
import com.lab_resultados.lab_resultados.domain.mapper.TestResultMapper;
import com.lab_resultados.lab_resultados.infraestructure.model.ResultStatus;
import com.lab_resultados.lab_resultados.infraestructure.model.TestResult;
import com.lab_resultados.lab_resultados.infraestructure.repository.TestResultRepository;
@Service
public class TestResultService implements ITestResultService {

    @Autowired
    private TestResultRepository testResultRepository;

    @Override
    public ResultDto<TestResultDto> create(TestResultDto dto) {
        TestResult entity = TestResultMapper.ToEntity(dto);
        TestResult saved = testResultRepository.save(entity);
        return ResultDto.ok(TestResultMapper.ToDto(saved));
    }

    @Override
    public ResultDto<TestResultDto> getById(Long id) {
        return testResultRepository.findById(id)
                .map(TestResultMapper::ToDto)
                .map(ResultDto::ok)
                .orElse(ResultDto.fail("TestResult not found with id " + id));
    }

    @Override
    public ResultDto<List<TestResultDto>> getAll() {
        List<TestResultDto> dtos =
                testResultRepository.findAll().stream()
                        .map(TestResultMapper::ToDto)
                        .toList();

        return ResultDto.ok(dtos);
    }

    @Override
    public ResultDto<TestResultDto> update(Long id, TestResultDto dto) {
        return testResultRepository.findById(id)
                .map(existing -> {
                    TestResult updated = TestResultMapper.ToEntity(existing, dto);
                    TestResult saved = testResultRepository.save(updated);
                    return ResultDto.ok(TestResultMapper.ToDto(saved));
                })
                .orElse(ResultDto.fail("TestResult not found with id " + id));
    }

    @Override
    public ResultDto<TestResultDto> delete(Long id) {
        return testResultRepository.findById(id)
                .map(existing -> {
                    testResultRepository.delete(existing);
                    return ResultDto.ok(TestResultMapper.ToDto(existing));
                })
                .orElse(ResultDto.fail("TestResult not found with id " + id));
    }

    @Override
    public ResultDto<TestResultDto> getByOrderTestId(Long orderTestId) {
        return testResultRepository.findByOrderTestId(orderTestId)
                .map(TestResultMapper::ToDto)
                .map(ResultDto::ok)
                .orElse(ResultDto.fail("TestResult not found for orderTestId " + orderTestId));
    }

    @Override
    public ResultDto<List<TestResultDto>> getByStatus(ResultStatus status) {
        List<TestResultDto> dtos =
                testResultRepository.findByStatus(status).stream()
                        .map(TestResultMapper::ToDto)
                        .toList();

        return ResultDto.ok(dtos);
    }

}
