package org.example.controller;

import org.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("ReportGenerator OK");
    }

    @GetMapping("/generate")
    public ResponseEntity<String> generateGet(
            @RequestParam(name = "format", defaultValue = "PDF") String format,
            @RequestParam(name = "userId", defaultValue = "unknown") String userId) {

        String result = reportService.generateReport(format, userId);
        return ResponseEntity.ok(result);
    }

    @PostMapping(value = "/generate", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, String>> generatePost(@RequestBody Map<String, String> body) {

        String format = body.getOrDefault("format", "PDF");
        String userId = body.getOrDefault("userId", "unknown");

        String result = reportService.generateReport(format, userId);

        Map<String, String> response = new HashMap<>();
        response.put("status", "ok");
        response.put("message", result);

        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, String>> upload(@RequestPart("file") MultipartFile file) throws IOException {

        String result = reportService.uploadFile(file);

        Map<String, String> response = new HashMap<>();
        response.put("status", "ok");
        response.put("message", result);

        return ResponseEntity.ok(response);
    }
}