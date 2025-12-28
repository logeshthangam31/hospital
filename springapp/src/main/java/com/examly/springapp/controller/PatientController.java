package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.model.Patient;
import com.examly.springapp.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

@PostMapping
 public ResponseEntity<Patient> addPatient(@RequestBody Patient patient)
 {
    Patient savePatient=patientService.addPatient(patient);
    return new ResponseEntity<>(savePatient,HttpStatus.CREATED);

 }

@GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id)
    {
        Patient patient = patientService.getPatientId(id);
        return new ResponseEntity<>(patient,HttpStatus.OK);
    }
@PutMapping("/{id}") 
public ResponseEntity<Patient> updatePatientById(@PathVariable Long id,@RequestBody Patient patient)
{

    Patient updatePatient=patientService.updatePatientById(id, patient);

    if(updatePatient==null)
    {
        
        return new ResponseEntity<>(patient, HttpStatus.OK);
    }
    return new ResponseEntity<>(updatePatient,HttpStatus.OK);

} 
    
}
