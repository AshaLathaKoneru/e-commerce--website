package com.example.demo.services;

import com.example.demo.models.errorlogs;

import java.util.List;

public interface errorlogsservices {

    errorlogs saveError(errorlogs errorLog);

    List<errorlogs> getAllErrors();

    errorlogs getErrorById(Integer id);

    List<errorlogs> getErrorsByModule(String module);

    List<errorlogs> getErrorsByErrorCode(String errorCode);
}
