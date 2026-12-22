package com.advancedJava.DatabaseFinal.services;

import com.advancedJava.DatabaseFinal.entities.DietitianInfo;
import com.advancedJava.DatabaseFinal.entities.Hospital;
import com.advancedJava.DatabaseFinal.entities.PatientVitals;

import com.advancedJava.DatabaseFinal.repository.DietitianInfoRepository;
import com.advancedJava.DatabaseFinal.repository.PatientHospitalRepository;
import com.advancedJava.DatabaseFinal.repository.PatientVitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FinalDatabaseService {

    @Autowired
    private PatientVitalRepository patientVitalRepository;
    @Autowired
    private PatientHospitalRepository patientHospitalRepository;
    @Autowired
    private DietitianInfoRepository dietitianInfoRepository;


    //Patients
    public List<PatientVitals> getAllPatientsVitals() {
        return (List<PatientVitals>) patientVitalRepository.findAll();
    }

    public Optional<PatientVitals> getPatientByPatientId(Long id) {
        return patientVitalRepository.findById(id);
    }

    public PatientVitals saveNewPatient(PatientVitals patientVitals){
        return patientVitalRepository.save(patientVitals);
    }
    public void deletePatient(Long id){
        patientVitalRepository.deleteById(id);
    }


    //Hospital
    public List<Hospital>getAllHospitalRooms(){
        return (List<Hospital>) patientHospitalRepository.findAll();
    }

    public Optional<Hospital> getHospitalRoomById(Long id){
        return patientHospitalRepository.findById(id);
    }
    public Hospital saveNewHospitalRoom(Hospital hospital){
        return patientHospitalRepository.save(hospital);
    }
    public void deleteHospitalRoom(Long roomNumber){
        patientHospitalRepository.deleteById(roomNumber);
    }

    //Dietitians
    public List<DietitianInfo>getAllDietitians() {
        return (List<DietitianInfo>)dietitianInfoRepository.findAll();
    }

    public Optional<DietitianInfo>getDietitianById(Long id){
        return dietitianInfoRepository.findById(id);
    }

    public DietitianInfo saveNewDietitianInfo(DietitianInfo dietitianInfo) {
        return dietitianInfoRepository.save(dietitianInfo);
    }

    public  void deleteDietitianInfo(Long id){
        dietitianInfoRepository.deleteById(id);
    }






}
