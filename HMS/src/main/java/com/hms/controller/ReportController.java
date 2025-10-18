package com.hms.controller;

import com.hms.dto.PatientDto;
import com.hms.model.Patient;
import com.hms.model.Report;
import com.hms.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @PostMapping("/add/{patientId}")
    public Report postReport(@PathVariable int patientId,
                             @RequestBody Report report) {
        return reportService.add(patientId, report);
    }
}
