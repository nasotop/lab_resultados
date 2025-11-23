package com.lab_resultados.lab_resultados.infraestructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lab_resultados.lab_resultados.infraestructure.model.ResultStatus;
import com.lab_resultados.lab_resultados.infraestructure.model.TestResult;

@Repository
public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    Optional<TestResult> findByOrderTestId(Long orderTestId);

    List<TestResult> findByStatus(ResultStatus status);
}
