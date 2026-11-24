package com.example.patientservice.mapper;

import com.example.patientservice.dto.PatientRequestDTO;
import com.example.patientservice.dto.PatientResponseDTO;
import com.example.patientservice.model.Patient;
import jakarta.validation.Valid;

import java.time.LocalDate;

public class PatientMapper {
    public static PatientResponseDTO toDTO (Patient patient){
        PatientResponseDTO newResponse = new PatientResponseDTO();
        newResponse.setId(patient.getId().toString());
        newResponse.setAddress(patient.getAddress());
        newResponse.setDateOfBirth(patient.getDateOfBirth().toString());
        newResponse.setEmail(patient.getEmail());
        newResponse.setName(patient.getName());
        return newResponse;
    }

    public static Patient toModel (PatientRequestDTO dto){
        Patient patient = new Patient();
        patient.setAddress(dto.getAddress());
        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());
        patient.setDateOfBirth(LocalDate.parse(dto.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(dto.getRegisteredDate()));
        return patient;
    }
}
