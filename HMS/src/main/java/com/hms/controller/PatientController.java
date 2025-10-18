package com.hms.controller;

import com.hms.dto.PatientDto;
import com.hms.dto.PatientReportDto;
import com.hms.model.Patient;
import com.hms.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("/add")
    public Patient add(@RequestBody Patient patient) {
        return patientService.add(patient);
    }

    @PostMapping("/add/{patientId}")
    public Patient add(@PathVariable int patientId,
            @Valid @RequestBody PatientDto patientDto) {

        return patientService.add(patientId,patientDto);
    }

    /*@GetMapping("/all")
    public List<PatientReportDto> getAllPatients() {
        return patientService.getAllPatientsWithReportCount();
    }*/


}
