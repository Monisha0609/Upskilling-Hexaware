package com.hms.controller;

import com.hms.model.PatientMedicalIllness;
import com.hms.service.PatientMedicalIllnessService;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PatientMedicalIllnessController {

    @Autowired
    private PatientMedicalIllnessService patientMedicalIllnessService;

    @PostMapping("/add/{patientId}/{illnessId}")
    public PatientMedicalIllness addPatientMedicalIllness(@PathVariable int patientId, @PathVariable int illnessId,
                                                          @RequestBody PatientMedicalIllness patientMedicalIllness) {
        return patientMedicalIllnessService.addPatientMedicalIllness(patientId,illnessId, patientMedicalIllness);
    }
    @GetMapping("/patients")
    public List<?> getPatientsByIllness(@RequestParam String illnessName){
        return patientMedicalIllnessService.getPatientByIllness(illnessName);
    }
}
