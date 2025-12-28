package com.examly.springapp.service;


import com.examly.springapp.model.Patient;

public interface PatientService {
     Patient addPatient(Patient patient);
     Patient getPatientId(Long id);
     Patient updatePatientById(Long id,Patient patient);




    
} 
