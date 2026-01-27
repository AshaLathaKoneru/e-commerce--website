package com.example.demo.controller;

import com.example.demo.models.errorlogs;
import com.example.demo.services.ErrorLogsService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/errorlogs")
public class ErrorLogsController {

    private final ErrorLogsService errorLogsService;

    public ErrorLogsController(ErrorLogsService errorLogsService) {
        this.errorLogsService = errorLogsService;
    }

    // 1️⃣ Create error log
    @PostMapping("/save")
    public ResponseEntity<errorlogs> saveError(@RequestBody errorlogs errorLog) {
        return ResponseEntity.ok(errorLogsService.saveError(errorLog));
    }

    // 2️⃣ Get all error logs
    @GetMapping("/all")
    public ResponseEntity<List<errorlogs>> getAllErrors() {
        return ResponseEntity.ok(errorLogsService.getAllErrors());
    }

    // 3️⃣ Get error by ID
    @GetMapping("/{id}")
    public ResponseEntity<errorlogs> getErrorById(@PathVariable Integer id) {
        return ResponseEntity.ok(errorLogsService.getErrorById(id));
    }

    // 4️⃣ Get errors by module
    @GetMapping("/module/{module}")
    public ResponseEntity<List<errorlogs>> getErrorsByModule(@PathVariable String module) {
        return ResponseEntity.ok(errorLogsService.getErrorsByModule(module));
    }

    // 5️⃣ Get errors by error code
    @GetMapping("/code/{errorCode}")
    public ResponseEntity<List<errorlogs>> getErrorsByErrorCode(@PathVariable String errorCode) {
        return ResponseEntity.ok(errorLogsService.getErrorsByErrorCode(errorCode));
    }
}
