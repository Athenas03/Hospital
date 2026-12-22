package com.advancedJava.DatabaseFinal;

import com.advancedJava.DatabaseFinal.entities.Hospital;
import com.advancedJava.DatabaseFinal.entities.PatientVitals;
import com.advancedJava.DatabaseFinal.expections.BadPatientHospitalRequest;
import com.advancedJava.DatabaseFinal.services.FinalDatabaseService;
import com.advancedJava.DatabaseFinal.services.PatientHospitalService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static com.advancedJava.DatabaseFinal.entities.RoomType.DOUBLE;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class PatientHospitalServiceTest {

    private FinalDatabaseService finalDatabaseService;
    private PatientHospitalService patientHospitalService;
    private Hospital hospital;

    @BeforeEach
    public void setup() {
        finalDatabaseService = mock(FinalDatabaseService.class);
        patientHospitalService = new PatientHospitalService(finalDatabaseService);
        hospital = new Hospital(1L, DOUBLE, 2);
    }

    @Test
    void testGetAllHospitalRooms() {
        when(finalDatabaseService.getAllHospitalRooms()).thenReturn(List.of(hospital, new Hospital()));

        assertEquals(2, patientHospitalService.getAllHospitalRooms().size());
    }

    @Test
    void testGetHospitalRoomById() {
        when(finalDatabaseService.getHospitalRoomById(1L)).thenReturn(Optional.of(hospital));

        assertSame(hospital, patientHospitalService.getHospitalRoomById(1L).orElse(null));
    }

    @Test
    void testAddNewHospitalRoom() throws BadPatientHospitalRequest {
        when(finalDatabaseService.getPatientByPatientId(1L)).thenReturn(Optional.of(new PatientVitals()));
        when(finalDatabaseService.saveNewHospitalRoom(hospital)).thenReturn(hospital);

        assertSame(hospital, patientHospitalService.addNewHospitalRoom(hospital));
    }

    @Test
    void testAddHospitalRoomWithoutRoomType() {
        hospital.setRoomType(null);

        assertThrows(BadPatientHospitalRequest.class, () -> patientHospitalService.addNewHospitalRoom(hospital));
        verify(finalDatabaseService, never()).saveNewHospitalRoom(any());
    }

    @Test
    void testAddHospitalRoomForUnknownPatient() {
        when(finalDatabaseService.getPatientByPatientId(1L)).thenReturn(Optional.empty());

        assertThrows(BadPatientHospitalRequest.class, () -> patientHospitalService.addNewHospitalRoom(hospital));
        verify(finalDatabaseService, never()).saveNewHospitalRoom(any());
    }

    @Test
    void testDeleteHospitalRoomKeepsPatient() throws BadPatientHospitalRequest {
        when(finalDatabaseService.getHospitalRoomById(1L)).thenReturn(Optional.of(hospital));

        patientHospitalService.deleteHospitalRoom(1L);

        verify(finalDatabaseService).deleteHospitalRoom(1L);
        verify(finalDatabaseService, never()).deletePatient(any());
    }

    @Test
    void testDeleteMissingHospitalRoom() {
        when(finalDatabaseService.getHospitalRoomById(1L)).thenReturn(Optional.empty());

        assertThrows(BadPatientHospitalRequest.class, () -> patientHospitalService.deleteHospitalRoom(1L));
    }
}
