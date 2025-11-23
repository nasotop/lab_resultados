package com.lab_resultados.lab_resultados.presentation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lab_resultados.lab_resultados.application.interfaces.ITestResultService;
import com.lab_resultados.lab_resultados.application.interfaces.ITestResultStatusService;
import com.lab_resultados.lab_resultados.domain.dataTransferObject.ResultDto;
import com.lab_resultados.lab_resultados.domain.dataTransferObject.TestResultDto;
import com.lab_resultados.lab_resultados.infraestructure.model.ResultStatus;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/test/results")
@CrossOrigin(origins = "*")
public class TestResultController {

    @Autowired
    private ITestResultService testResultService;

    @Autowired
    private ITestResultStatusService testResultStatusService;

    @PostMapping
    public ResponseEntity<ResultDto<TestResultDto>> create(@RequestBody TestResultDto dto) {
        ResultDto<TestResultDto> result = testResultService.create(dto);
        return buildResponse(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResultDto<TestResultDto>> getById(@PathVariable Long id) {
        ResultDto<TestResultDto> result = testResultService.getById(id);
        return buildResponse(result);
    }

    @GetMapping
    public ResponseEntity<ResultDto<List<TestResultDto>>> getAll() {
        ResultDto<List<TestResultDto>> result = testResultService.getAll();
        return buildResponse(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResultDto<TestResultDto>> update(
            @PathVariable Long id,
            @RequestBody TestResultDto dto) {

        ResultDto<TestResultDto> result = testResultService.update(id, dto);
        return buildResponse(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResultDto<TestResultDto>> delete(@PathVariable Long id) {
        ResultDto<TestResultDto> result = testResultService.delete(id);
        return buildResponse(result);
    }

    @GetMapping("/order-test/{orderTestId}")
    public ResponseEntity<ResultDto<TestResultDto>> getByOrderTestId(@PathVariable Long orderTestId) {
        ResultDto<TestResultDto> result = testResultService.getByOrderTestId(orderTestId);
        return buildResponse(result);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ResultDto<List<TestResultDto>>> getByStatus(@PathVariable ResultStatus status) {
        ResultDto<List<TestResultDto>> result = testResultService.getByStatus(status);
        return buildResponse(result);
    }

    @GetMapping("status")
    public ResponseEntity<ResultDto<List<String>>> getAllStatus() {
        ResultDto<List<String>> result = testResultStatusService.getAllStatuses();
        return buildResponse(result);
    }

    private <T> ResponseEntity<ResultDto<T>> buildResponse(ResultDto<T> result) {
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().body(result);
    }
}
