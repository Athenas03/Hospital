package com.advancedJava.DatabaseFinal.services;

import com.advancedJava.DatabaseFinal.entities.PatientVitals;
import com.advancedJava.DatabaseFinal.expections.BadPatientVitalsRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientVitalsService {
    private final FinalDatabaseService finalDatabaseService;

    @Autowired
    public PatientVitalsService(FinalDatabaseService finalDatabaseService) {
        this.finalDatabaseService = finalDatabaseService;
    }

    public List<PatientVitals> getAllPatientsVitals() {
        return finalDatabaseService.getAllPatientsVitals();
    }

    public Optional<PatientVitals> getPatientByPatientId(Long id) {
        System.out.println("Calling getPatientByPatientId in Service with ID: " + id);
        Optional<PatientVitals> patient = finalDatabaseService.getPatientByPatientId(id);
        System.out.println("Result from finalDatabaseService: " + patient);
        return patient;
    }

    public PatientVitals addNewPatient(PatientVitals patientVitals) throws BadPatientVitalsRequest {
        if (patientVitals.getFirstName() == null || patientVitals.getFirstName().isBlank()) {
            throw new BadPatientVitalsRequest("Patient first name is required.  ");
        }
        if (patientVitals.getLastName() == null || patientVitals.getLastName().isBlank()) {
            throw new BadPatientVitalsRequest("Patient last name is required. ");
        }
        if (patientVitals.getMiddleName() == null || patientVitals.getMiddleName().isBlank()) {
            throw new BadPatientVitalsRequest("Patient middle name is required. ");
        }
        if (patientVitals.getSsn() == null || patientVitals.getSsn().isBlank()) {
            throw new BadPatientVitalsRequest("Patient Social Security number is required. ");
        }
        if (patientVitals.getAge() <= 0) {
            throw new BadPatientVitalsRequest("Patient Age is required. ");
        }
        if (patientVitals.getHeight() <= 0) {
            throw new BadPatientVitalsRequest("Patient Height is required. ");
        }
        if (patientVitals.getWeight() <= 0) {
            throw new BadPatientVitalsRequest("Patient Weight is required. ");
        }
        if (patientVitals.getBirthday() == null || patientVitals.getBirthday().isBlank()) {
            throw new BadPatientVitalsRequest("Patient Birthday is required. mm/dd/yyyy ");
        }
        if (patientVitals.getSymptoms() == null || patientVitals.getSymptoms().isBlank()) {
            throw new BadPatientVitalsRequest("Patient symptoms required. ");
        }
        return finalDatabaseService.saveNewPatient(patientVitals);
    }
    public PatientVitals updatePatientVitals(PatientVitals patientVitals, Long id) throws BadPatientVitalsRequest {
        Optional<PatientVitals> existingPatient = finalDatabaseService.getPatientByPatientId(id);

        if (existingPatient.isEmpty()) {
            throw new BadPatientVitalsRequest("Patient Id " + id + " is invalid. Unable to update patient");
        }
        patientVitals.setId(id);
        return finalDatabaseService.saveNewPatient(patientVitals);
    }

    public void deletePatient(Long id)throws BadPatientVitalsRequest{
        if(finalDatabaseService.getPatientByPatientId(id).isEmpty()){
            throw new BadPatientVitalsRequest("Patient"+id+"is invalid");
        }
        finalDatabaseService.deletePatient(id);
    }

}
