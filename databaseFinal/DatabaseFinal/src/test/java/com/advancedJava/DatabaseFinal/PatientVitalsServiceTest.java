package com.advancedJava.DatabaseFinal;

import com.advancedJava.DatabaseFinal.entities.PatientVitals;
import com.advancedJava.DatabaseFinal.expections.BadPatientVitalsRequest;
import com.advancedJava.DatabaseFinal.services.FinalDatabaseService;
import com.advancedJava.DatabaseFinal.services.PatientVitalsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static com.advancedJava.DatabaseFinal.entities.Diagnosis.DIGESTIVE;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PatientVitalsServiceTest {

    private FinalDatabaseService finalDatabaseService;
    private PatientVitalsService patientVitalsService;
    private PatientVitals patientVitals;

    @BeforeEach
    public void setUp() {
        finalDatabaseService = mock(FinalDatabaseService.class);
        patientVitalsService = new PatientVitalsService(finalDatabaseService);
        patientVitals = new PatientVitals("John", "Joe", "A", "000-00-0000", 23, 65.0, 160.0,
                "01/01/2000", "chest pain", DIGESTIVE);
    }

    @Test
    void testGetAllPatientsVitals() {
        List<PatientVitals> patients = List.of(patientVitals, new PatientVitals());
        when(finalDatabaseService.getAllPatientsVitals()).thenReturn(patients);

        assertEquals(patients, patientVitalsService.getAllPatientsVitals());
    }

    @Test
    void testGetPatientByPatientId() {
        when(finalDatabaseService.getPatientByPatientId(1L)).thenReturn(Optional.of(patientVitals));

        assertSame(patientVitals, patientVitalsService.getPatientByPatientId(1L).orElse(null));
    }

    @Test
    void testAddNewPatient() throws BadPatientVitalsRequest {
        when(finalDatabaseService.saveNewPatient(patientVitals)).thenReturn(patientVitals);

        assertSame(patientVitals, patientVitalsService.addNewPatient(patientVitals));
    }

    @Test
    void testAddPatientWithoutFirstName() {
        patientVitals.setFirstName(" ");

        assertThrows(BadPatientVitalsRequest.class, () -> patientVitalsService.addNewPatient(patientVitals));
        verify(finalDatabaseService, never()).saveNewPatient(any());
    }

    @Test
    void testDeleteMissingPatient() {
        when(finalDatabaseService.getPatientByPatientId(1L)).thenReturn(Optional.empty());

        assertThrows(BadPatientVitalsRequest.class, () -> patientVitalsService.deletePatient(1L));
        verify(finalDatabaseService, never()).deletePatient(any());
    }
}
