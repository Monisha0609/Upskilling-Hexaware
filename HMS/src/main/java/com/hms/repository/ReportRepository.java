package com.hms.repository;

import com.hms.model.Patient;
import com.hms.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportRepository extends JpaRepository<Report, Integer> {

    long countByPatient(Patient patient);

}


