package com.hms.controller;

import com.hms.model.MedicalIllness;
import com.hms.service.MedicalIllnessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/medicalillness")
public class MedicalIllnessController {

    @Autowired
    private MedicalIllnessService medicalIllnessService;

    @PostMapping("/add")
    public MedicalIllness addMedicalIllness(@RequestBody MedicalIllness medicalIllness) {
        return medicalIllnessService.save(medicalIllness);
    }

}
