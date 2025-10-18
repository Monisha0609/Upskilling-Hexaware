package com.hms.mapper;

import com.hms.dto.PatientDto;
import com.hms.model.Patient;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PatientMapper {


    public PatientDto fromEntityToDto(Patient patient){
        PatientDto dto = new PatientDto(
                patient.getName(),
                patient.getCity(),
                patient.getIdProof().name()
        );
        return dto;
    }

    public List<PatientDto> fromEntityListToDtoList(List<Patient> list){ //list to list conversion
        List<PatientDto> listDto = new ArrayList<>();
        list.forEach(p->{
            PatientDto dto = fromEntityToDto(p);
            listDto.add(dto);
        });
        return listDto;
    }
}
