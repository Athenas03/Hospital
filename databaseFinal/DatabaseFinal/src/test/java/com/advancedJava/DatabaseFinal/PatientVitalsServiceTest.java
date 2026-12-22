package com.advancedJava.DatabaseFinal;


import com.advancedJava.DatabaseFinal.entities.Diagnosis;
import com.advancedJava.DatabaseFinal.entities.PatientVitals;

import com.advancedJava.DatabaseFinal.services.FinalDatabaseService;
import com.advancedJava.DatabaseFinal.services.PatientVitalsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.advancedJava.DatabaseFinal.entities.Diagnosis.DIGESTIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.Mockito.when;

@SpringBootTest
class PatientVitalsServiceTest {

    @Autowired
    PatientVitalsService patientVitalsService;
    PatientVitals patientVitals;

    @Mock
    FinalDatabaseService finalDatabaseService;

    @BeforeEach
    public void setUp() {


        patientVitals = new PatientVitals();
        patientVitals.setFirstName("John");
        patientVitals.setLastName("Joe");
        patientVitals.setMiddleName("A");
        patientVitals.setSsn("123-45-6789");
        patientVitals.setAge(23);
        patientVitals.setHeight(65.0);
        patientVitals.setWeight(160.0);
        patientVitals.setBirthday("01/01/2000");
        patientVitals.setSymptoms("chest pain");
        patientVitals.setDiagnosis(DIGESTIVE);


    }

    @Test
    void testGetAddPatientsVitals() {
        PatientVitals one = new PatientVitals("john", "joe", "r", "123-123-1234", 30, 60.0, 120.0, "01/01/2001", "vomiting", DIGESTIVE);
        PatientVitals two = new PatientVitals("kevin", "loe", "w", "111-111-1111", 20, 65.0, 120.0, "01/01/2001", "vomiting", DIGESTIVE);

        List<PatientVitals> testList = new ArrayList<>();
        testList.add(one);
        testList.add(two);

        when(finalDatabaseService.getAllPatientsVitals()).thenReturn(testList);
        List<PatientVitals> actualList = patientVitalsService.getAllPatientsVitals();

        assert (testList == actualList);

    }

    @Test
    public void getAllPatientStatisticsTest() {
        PatientVitals first = new PatientVitals("john", "joe", "r", "123-123-1234", 30, 60.0, 120.0, "01/01/2001", "vomiting", DIGESTIVE);
        PatientVitals second = new PatientVitals("kevin", "loe", "w", "111-111-1111", 20, 65.0, 120.0, "01/01/2001", "vomiting", DIGESTIVE);
        List<PatientVitals> testList = new ArrayList<>();
        testList.add(first);
        testList.add(second);
        when(finalDatabaseService.getAllPatientsVitals()).thenReturn(testList);
       // List<PatientVitals> actualList = PatientVitalsService.getAllPatientVitals();
       // assert (testList == actualList);

    }

    @Test
    public void getPatientStatisticsByPatientId() {
        PatientVitals test = new PatientVitals("john", "joe", "r", "123-123-1234", 30, 60.0, 120.0, "01/01/2001", "vomiting", DIGESTIVE);
        Long patientId = 1L;
        when(finalDatabaseService.getPatientByPatientId(patientId)).thenReturn(Optional.of(test));
        Optional<PatientVitals> actualTest = patientVitalsService.getPatientByPatientId(patientId);
        assert (test == actualTest.get());


    }
}
