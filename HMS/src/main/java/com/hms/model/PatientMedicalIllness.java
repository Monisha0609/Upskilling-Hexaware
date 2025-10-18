package com.hms.model;

import com.hms.enums.IllnessName;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table( name ="patient_medical_illness")
public class PatientMedicalIllness {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;

        @ManyToOne
        private MedicalIllness medicalIllness;


        @ManyToOne
        private Patient patient;

        private LocalDate sinceWhen;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public MedicalIllness getMedicalIllness() {
        return medicalIllness;
    }

    public void setMedicalIllness(MedicalIllness medicalIllness) {
        this.medicalIllness = medicalIllness;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public LocalDate getSinceWhen() {
        return sinceWhen;
    }

    public void setSinceWhen(LocalDate sinceWhen) {
        this.sinceWhen = sinceWhen;
    }
}
