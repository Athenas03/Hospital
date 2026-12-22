package com.advancedJava.DatabaseFinal;

import com.advancedJava.DatabaseFinal.entities.Hospital;
import com.advancedJava.DatabaseFinal.expections.BadPatientHospitalRequest;
import com.advancedJava.DatabaseFinal.services.FinalDatabaseService;
import com.advancedJava.DatabaseFinal.services.PatientHospitalService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mock;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.advancedJava.DatabaseFinal.entities.RoomType.DOUBLE;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class PatientHospitalServiceTest {

    @Autowired
    private PatientHospitalService patientHospitalService;
    private Hospital hospital;
    @Mock
    private FinalDatabaseService finalDatabaseService;

    @BeforeEach
    public void setup() {
        //hospital = new hosiptalRoom();
        hospital.setRoomNumber(2);
        hospital.setRoomType(DOUBLE);

    }

    @Test
    void testGetAllHospitalRooms() {
        List<Hospital> hospitalList = new ArrayList<>();
        hospitalList.add(new Hospital());
        hospitalList.add(new Hospital());

        when(finalDatabaseService.getAllHospitalRooms()).thenReturn(hospitalList);

        List<Hospital> result = patientHospitalService.getAllHospitalRooms();

        assertEquals(2, result.size());
    }

    @Test
    void testGetHospitalRoomById() {
        Long roomNumber = 1L;
        Hospital sampleHospital = new Hospital();
        when(finalDatabaseService.getHospitalRoomById(roomNumber)).thenReturn(Optional.of(sampleHospital));

        Optional<Hospital> result = patientHospitalService.getHospitalRoomById(roomNumber);

        assertEquals(sampleHospital, result.orElse(null));
    }

    @Test
    void testAddNewHospitalRoom() throws BadPatientHospitalRequest {
        Hospital sampleHospital = new Hospital();
        when(finalDatabaseService.saveNewHospitalRoom(any())).thenReturn(sampleHospital);

        Hospital result = patientHospitalService.addNewHospitalRoom(new Hospital());

        assertEquals(sampleHospital, result);
    }

    @Test
    public void testGetPatientLocationById() {
        Long patient_id = 1L;
        Optional<Hospital> PatientLocationOptional = patientHospitalService.getHospitalRoomById(patient_id);

        assertNotNull(PatientLocationOptional);
    }






}
