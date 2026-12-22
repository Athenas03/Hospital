package com.advancedJava.DatabaseFinal.services;

import com.advancedJava.DatabaseFinal.entities.DietitianInfo;
import com.advancedJava.DatabaseFinal.expections.BadDietitianInfoRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DietitianInfoService {
    private final FinalDatabaseService finalDatabaseService;



    @Autowired
    public DietitianInfoService(FinalDatabaseService finalDatabaseService) {
        this.finalDatabaseService = finalDatabaseService;

    }

    public List<DietitianInfo> getAllDietitians() {
        return finalDatabaseService.getAllDietitians();
    }

    public Optional<DietitianInfo> getDietitianById(Long id) {
        return finalDatabaseService.getDietitianById(id);
    }

    public DietitianInfo addNewDietitianInfo(DietitianInfo dietitianInfo) throws BadDietitianInfoRequest {
        if (dietitianInfo.getPatientID() == null || dietitianInfo.getPatientID() < 0) {
            throw new BadDietitianInfoRequest("Patient Id is required");
        }
        if (dietitianInfo.getCurrentWeight() <= 0) {
            throw new BadDietitianInfoRequest("Patient Weight required");
        }
        if (dietitianInfo.getWeightChange() < 0) {
            throw new BadDietitianInfoRequest("Patient Weight change required");
        }
        if (dietitianInfo.getWoundLocation() == null || dietitianInfo.getWoundLocation().isBlank()) {
            throw new BadDietitianInfoRequest("Patient Wound location is required");
        }
        if (dietitianInfo.getTubeFeeding() == null) {
            throw new BadDietitianInfoRequest("Patient tube feeding status is required");

        }
        if (dietitianInfo.getDoctor() == null || dietitianInfo.getDoctor().isBlank()) {
            throw new BadDietitianInfoRequest("Patient Doctor required");

        }
        if (finalDatabaseService.getPatientByPatientId(dietitianInfo.getPatientID()).isEmpty()) {
            throw new BadDietitianInfoRequest("Patient :" + dietitianInfo.getPatientID() + "is not in the system" +
                    "could not add new info");
        }
        return finalDatabaseService.saveNewDietitianInfo(dietitianInfo);


    }


    public DietitianInfo updateDietitianInfo(DietitianInfo dietitianInfo, Long id) throws BadDietitianInfoRequest {
        Optional<DietitianInfo> existingDietitianOptional =finalDatabaseService.getDietitianById(id);
        if(existingDietitianOptional.isEmpty()){
            throw new BadDietitianInfoRequest("The Patient with ID of " + id + " does not exist. Update failed");
        }
        DietitianInfo existingDietitian = existingDietitianOptional.get();

        // only the fields sent in the request are changed
        if (dietitianInfo.getPatientID() != null) {
            existingDietitian.setPatientID(dietitianInfo.getPatientID());
        }

        if (dietitianInfo.getCurrentWeight() > 0) {

            double newWeight = dietitianInfo.getCurrentWeight();

            double weightChange= newWeight-existingDietitian.getCurrentWeight();

            existingDietitian.setCurrentWeight(newWeight);
            existingDietitian.setWeightChange(weightChange);

        }

        if (dietitianInfo.getWoundLocation() != null) {
            existingDietitian.setWoundLocation(dietitianInfo.getWoundLocation());
        }

        if (dietitianInfo.getTubeFeeding() != null) {
            existingDietitian.setTubeFeeding(dietitianInfo.getTubeFeeding());
        }

        if (dietitianInfo.getDoctor() != null) {
            existingDietitian.setDoctor(dietitianInfo.getDoctor());
        }
        return finalDatabaseService.saveNewDietitianInfo(existingDietitian);
    }


    public void deleteDietitianInfo(Long id)throws BadDietitianInfoRequest {
        if(finalDatabaseService.getDietitianById(id).isEmpty()){
            throw new BadDietitianInfoRequest("Dietitian "+id+ "is invalid");

        }
         finalDatabaseService.deleteDietitianInfo(id);
    }



}
