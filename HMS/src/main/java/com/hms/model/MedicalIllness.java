package com.hms.model;

import com.hms.enums.IllnessName;
import jakarta.persistence.*;

@Entity
@Table(name = "medical_illness")
public class MedicalIllness {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    private IllnessName illnessName;
}
