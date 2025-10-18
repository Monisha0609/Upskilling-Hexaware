package com.hms.dto;

import org.springframework.stereotype.Component;

@Component
public class PatientReportDto {

    private int id;
    private String name;
    private String city;
    private String idProof;
    private long numberOfReports;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getIdProof() {
        return idProof;
    }

    public void setIdProof(String idProof) {
        this.idProof = idProof;
    }

    public long getNumberOfReports() {
        return numberOfReports;
    }

    public void setNumberOfReports(long numberOfReports) {
        this.numberOfReports = numberOfReports;
    }

    public PatientReportDto(int id, String name, String city, String idProof, long numberOfReports) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.idProof = idProof;
        this.numberOfReports = numberOfReports;
    }

    public PatientReportDto() {
    }
}
