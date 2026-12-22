package com.advancedJava.DatabaseFinal.controller;

import com.advancedJava.DatabaseFinal.entities.DietitianInfo;
import com.advancedJava.DatabaseFinal.entities.Hospital;
import com.advancedJava.DatabaseFinal.entities.PatientVitals;
import com.advancedJava.DatabaseFinal.expections.BadDietitianInfoRequest;
import com.advancedJava.DatabaseFinal.expections.BadPatientHospitalRequest;
import com.advancedJava.DatabaseFinal.expections.BadPatientVitalsRequest;
import com.advancedJava.DatabaseFinal.services.DietitianInfoService;
import com.advancedJava.DatabaseFinal.services.PatientHospitalService;
import com.advancedJava.DatabaseFinal.services.PatientVitalsService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;



@RestController
public class FinalDatabaseController {
    private final PatientVitalsService patientVitalsService;
    private final PatientHospitalService patientHospitalService;
    private final DietitianInfoService dietitianInfoService;

    @Autowired
    FinalDatabaseController(PatientVitalsService patientVitalsService,
                            PatientHospitalService patientHospitalService,
                            DietitianInfoService dietitianInfoService) {
        this.patientVitalsService = patientVitalsService;
        this.patientHospitalService = patientHospitalService;
        this.dietitianInfoService = dietitianInfoService;


    }

    //PatientVitals

    @GetMapping(value = "getAllPatientsVitals")
    public List<PatientVitals> getAllPatientsVitals() {
        System.out.println("Called getAllPatientsVitals ()");
        return patientVitalsService.getAllPatientsVitals();

    }

    @GetMapping(value = "getPatientByPatientId")
    public Optional<PatientVitals> getPatientByPatientId(@RequestParam Long id) {
        System.out.println("Called getPatientId " + id);
        return patientVitalsService.getPatientByPatientId(id);

    }

    @PostMapping(value = "addNewPatient")
    public PatientVitals addNewPatient(@RequestBody PatientVitals patientVitals) throws BadPatientVitalsRequest {
        System.out.println("Add new Patient" + patientVitals.toString());
        return patientVitalsService.addNewPatient(patientVitals);
    }


    @DeleteMapping(value = "deletePatient")
    public void deletePatient(@RequestParam Long id) throws BadPatientVitalsRequest {
        System.out.println("Deleting Patient " + id);
        patientVitalsService.deletePatient(id);
    }

    //Hospital

    @GetMapping(value = "getAllHospitalRooms")
    public List<Hospital> getAllHospitalRooms() {
        System.out.println("Called getAllHospitalRooms()");
        return patientHospitalService.getAllHospitalRooms();
    }

    @GetMapping(value = "GetHospitalRoomById")
    public Optional<Hospital> GetHospitalRoomById(@RequestParam Long patientID) {
        System.out.println("Called getRoomById " + patientID);
        return patientHospitalService.getHospitalRoomById(patientID);

    }

    @PostMapping(value = "addHospitalRoom")
    public Hospital addNewHospitalRoom(@RequestBody Hospital hospital) throws BadPatientHospitalRequest {
        System.out.println("Add New Hospital Room" + hospital.toString());
        return patientHospitalService.addNewHospitalRoom(hospital);
    }

    @DeleteMapping(value = "deleteHospitalRoom")
    public void deleteHospitalRoom(@RequestParam Long roomNumber) throws BadPatientHospitalRequest {
        System.out.println("Deleting Hospital room" + roomNumber);
        if (patientHospitalService.getHospitalRoomById(roomNumber).isEmpty()) {
            throw new BadPatientHospitalRequest("Hospital room with ID " + roomNumber + " not found");
        }
        patientHospitalService.deleteHospitalRoom(roomNumber);
    }


    //Dietitians
    @GetMapping(value = "getAllDietitians")
    public List<DietitianInfo> getAllDietitians() {
        System.out.println("Called getAllDietitians");
        return dietitianInfoService.getAllDietitians();
    }

    @GetMapping(value = "getDietitiansById")
    public Optional<DietitianInfo> getDietitianById(@RequestParam Long patientID) {
        System.out.println("Called getDietitiansById" + patientID);
        return dietitianInfoService.getDietitianById(patientID);
    }

    @PostMapping(value = "addDietitian")
    public DietitianInfo addDietitian(@RequestBody DietitianInfo dietitianInfo) throws BadDietitianInfoRequest {
        System.out.println("Add new Dietitian Info" + dietitianInfo.toString());
        return dietitianInfoService.addNewDietitianInfo(dietitianInfo);
    }

    @PatchMapping(value = "updateDietitianInfo")
    public DietitianInfo updateDietitianInfo(@RequestBody DietitianInfo dietitianInfo, @RequestParam Long id)
            throws BadDietitianInfoRequest {
        System.out.println("Update Dietitian Info " + dietitianInfo.getId() + " with id " + id);
        return dietitianInfoService.updateDietitianInfo(dietitianInfo, id);
    }

    @DeleteMapping(value = "deleteDietitianInfo")
    public void deleteDietitianInfo(@RequestParam Long id) throws BadDietitianInfoRequest {
        System.out.println("Deleting dietitian info " + id);
        dietitianInfoService.deleteDietitianInfo(id);
    }


    ///GetAllPatientInfo
    @GetMapping(value = "getAllPatientInfo")
    public ResponseEntity<Object> getAllPatientInfo(@RequestParam Long id) {
        try {
            System.out.println("Fetching patient vitals for ID: " + id);
            PatientVitals patientVitals = patientVitalsService.getPatientByPatientId(id).orElse(null);

            System.out.println("Fetching hospital information for ID: " + id);
            Hospital hospital = patientHospitalService.getHospitalRoomById(id).orElse(null);

            System.out.println("Fetching dietitian information for ID: " + id);
            DietitianInfo dietitianInfo = dietitianInfoService.getDietitianById(id).orElse(null);

            if (patientVitals == null || hospital == null || dietitianInfo == null) {
                return ResponseEntity.badRequest().body("Patient with ID " + id + " not found in database");
            }

            Map<String, Object> allPatientInfo = new HashMap<>();
            allPatientInfo.put("PatientVitals", patientVitals);
            allPatientInfo.put("Hospital", hospital);
            allPatientInfo.put("DietitianInfo", dietitianInfo);

            return ResponseEntity.ok(allPatientInfo);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error");
        }
    }
}
