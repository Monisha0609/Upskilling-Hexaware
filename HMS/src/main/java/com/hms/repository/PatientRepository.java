package com.hms.repository;

import com.hms.dto.PatientReportDto;
import com.hms.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {


    @Query("SELECT new com.example.demo.dto.PatientReportDto(" +
            "p.id, p.name, p.city, p.idProof, COUNT(r)) " +
            "FROM Patient p LEFT JOIN Report r ON r.patient = p " +
            "GROUP BY p.id, p.name, p.city, p.idProof")
          List<PatientReportDto> fetchAllPatientsWithReportCount();

}
