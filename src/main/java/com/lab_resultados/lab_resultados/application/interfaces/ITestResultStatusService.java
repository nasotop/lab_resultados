package com.lab_resultados.lab_resultados.application.interfaces;

import java.util.List;

import com.lab_resultados.lab_resultados.domain.dataTransferObject.ResultDto;

public interface ITestResultStatusService {

    ResultDto<List<String>> getAllStatuses();

}