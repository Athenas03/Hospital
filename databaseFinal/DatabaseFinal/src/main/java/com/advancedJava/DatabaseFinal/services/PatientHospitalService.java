package com.advancedJava.DatabaseFinal.services;

import com.advancedJava.DatabaseFinal.entities.DietitianInfo;
import com.advancedJava.DatabaseFinal.entities.Hospital;

import com.advancedJava.DatabaseFinal.expections.BadDietitianInfoRequest;
import com.advancedJava.DatabaseFinal.expections.BadPatientHospitalRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientHospitalService {

      private final FinalDatabaseService finalDatabaseService;


    @Autowired
    public PatientHospitalService(FinalDatabaseService finalDatabaseService) {
        this.finalDatabaseService = finalDatabaseService;

    }

    public List<Hospital> getAllHospitalRooms() {
        return finalDatabaseService.getAllHospitalRooms();
    }
    public Optional<Hospital> getHospitalRoomById(Long roomNumber){
        return finalDatabaseService.getHospitalRoomById(roomNumber);
    }
    public Hospital addNewHospitalRoom(Hospital hospital) throws BadPatientHospitalRequest{
        if(hospital.getPatientID() <=0){
            throw new BadPatientHospitalRequest("Patient Id is required ");
        }
        if(hospital.getRoomNumber()<=0){
            throw new BadPatientHospitalRequest("Patient room number is required");
        }
        if (hospital.getRoomType() == null) {
            throw new BadPatientHospitalRequest("Patient room type required");
        }
        if(finalDatabaseService.getPatientByPatientId(hospital.getPatientID()).isEmpty()){
            throw new BadPatientHospitalRequest("Room is unavailable");
        }
        return finalDatabaseService.saveNewHospitalRoom(hospital);
        }

        public Hospital updateHospitalRoom(Hospital hospital,Long id)throws BadPatientHospitalRequest{
        if(finalDatabaseService.getHospitalRoomById(id).isEmpty())
            throw new BadPatientHospitalRequest("Hospital Room patient "+id+ "is invalid.Unable to update room");

        hospital.setId(id);
        return finalDatabaseService.saveNewHospitalRoom(hospital);
        }
        public DietitianInfo updateDietitianInfo(DietitianInfo dietitianInfo, Long id) throws BadDietitianInfoRequest {
        if (finalDatabaseService.getDietitianById(id).isEmpty()){
            throw new BadDietitianInfoRequest("The Patient with ID of " + id + " does not exist. Update failed");
        }

        return finalDatabaseService.saveNewDietitianInfo(dietitianInfo);
         }

        public void deleteHospitalRoom(Long roomNumber)throws  BadPatientHospitalRequest{
        if(finalDatabaseService.getHospitalRoomById(roomNumber).isEmpty()){
            throw new BadPatientHospitalRequest("Hospital room"+roomNumber+ "is invalid");

        }
        finalDatabaseService.deleteHospitalRoom(roomNumber);
        }


}
