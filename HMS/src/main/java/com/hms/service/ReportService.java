package com.hms.service;

import com.hms.model.Patient;
import com.hms.model.Report;
import com.hms.repository.PatientRepository;
import com.hms.repository.ReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ReportService {
    private ReportRepository reportRepository;
    private PatientRepository patientRepository;


    public ReportService(ReportRepository reportRepository, PatientRepository patientRepository) {
        super();
        this.reportRepository = reportRepository;
        this.patientRepository = patientRepository;
    }

    public Report add(int patientId, Report report) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Invalid patient ID: " + patientId));

        report.setPatient(patient);

        return reportRepository.save(report);
    }

}
