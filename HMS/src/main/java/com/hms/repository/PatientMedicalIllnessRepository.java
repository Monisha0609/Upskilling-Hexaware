package com.hms.repository;

import com.hms.model.PatientMedicalIllness;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientMedicalIllnessRepository extends JpaRepository<PatientMedicalIllness, Integer> {

    @Query("""
                    Select pmi.patient from PatientMedicalIllness pmi
                    where pmi.medicalIllness.Illnessname = ?1
                     """)
    List<?> findPatientsByMedicalIllness(String illnessName);

}
