package com.hms.service;

import com.hms.model.MedicalIllness;
import com.hms.repository.MedicalIllnessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MedicalIllnessService {

    @Autowired
    private MedicalIllnessRepository medicalIllnessRepository;

    public MedicalIllnessService(MedicalIllnessRepository medicalIllnessRepository) {
        this.medicalIllnessRepository = medicalIllnessRepository;
    }

    public MedicalIllness save(MedicalIllness medicalIllness) {
        return medicalIllnessRepository.save(medicalIllness);
    }
}
