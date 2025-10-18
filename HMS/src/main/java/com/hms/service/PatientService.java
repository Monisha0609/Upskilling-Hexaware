package com.hms.service;

import com.hms.dto.PatientDto;
import com.hms.dto.PatientReportDto;
import com.hms.enums.IdProof;
import com.hms.model.Patient;
import com.hms.repository.PatientRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }





    public Patient add(int patientId, PatientDto patientDto) {
        //IdProof idProof =  IdProof.valueOf(PatientDto.getIdProof().toUpperCase());
        IdProof idProof = IdProof.valueOf(patientDto.getIdProof().toUpperCase());
        Patient patient =  patientRepository
                .findById(patientId)
                .orElseThrow(()->new RuntimeException("patient Id Invalid"));


        patient.setName(patientDto.getName());
        patient.setCity(patientDto.getCity());
        patient.setIdProof(idProof);
        return patientRepository.save(patient);
    }

    public Patient add(Patient patient) {
        return patientRepository.save(patient);
    }

   /* public List<PatientReportDto> getAllPatientsWithReportCount() {
        return patientRepository.fetchAllPatientsWithReportCount();
}*/
}
