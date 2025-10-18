package com.hms.service;

import com.hms.enums.IllnessName;
import com.hms.model.MedicalIllness;
import com.hms.model.Patient;
import com.hms.model.PatientMedicalIllness;
import com.hms.repository.MedicalIllnessRepository;
import com.hms.repository.PatientMedicalIllnessRepository;
import com.hms.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientMedicalIllnessService{

    @Autowired
    private final PatientMedicalIllnessRepository patientMedicalIllnessRepository;
    private final PatientRepository patientRepository;
    private final MedicalIllnessRepository medicalIllnessRepository;


    public PatientMedicalIllnessService(PatientMedicalIllnessRepository patientMedicalIllnessRepository, PatientRepository patientRepository,
                                        MedicalIllnessRepository medicalIllnessRepository) {
        this.patientMedicalIllnessRepository = patientMedicalIllnessRepository;
        this.patientRepository = patientRepository;
        this.medicalIllnessRepository = medicalIllnessRepository;
    }



    public List<?>getPatientByIllness(String illnessName){
        return patientMedicalIllnessRepository.findPatientsByMedicalIllness(illnessName);
    }


    public PatientMedicalIllness addPatientMedicalIllness(int patientId, int illnessId, PatientMedicalIllness patientMedicalIllness) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Invalid Patient ID: " + patientId));


        MedicalIllness medicalIllness = medicalIllnessRepository.findById(illnessId)
                .orElseThrow(() -> new RuntimeException("Invalid Medical Illness ID: " +illnessId));



        patientMedicalIllness.setPatient(patient);


        patientMedicalIllness.setMedicalIllness(medicalIllness);



        return patientMedicalIllnessRepository.save(patientMedicalIllness);

    }
}
