package com.hms.dto;

import com.hms.enums.IdProof;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class PatientDto {


    @NotBlank
    private String name;

    @NotBlank
    private String city;

    @NotBlank
    private String idProof;




    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdProof() {
        return idProof;
    }

    public void setIdProof(String idProof) {
        this.idProof = idProof;
    }

    public PatientDto(String name, String city, String idProof) {
        this.name = name;
        this.city = city;
        this.idProof = idProof;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }



    public PatientDto() {
    }
}
