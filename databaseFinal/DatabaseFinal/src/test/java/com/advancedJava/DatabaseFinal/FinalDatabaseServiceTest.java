package com.advancedJava.DatabaseFinal;

import com.advancedJava.DatabaseFinal.entities.Hospital;
import com.advancedJava.DatabaseFinal.entities.PatientVitals;
import com.advancedJava.DatabaseFinal.services.FinalDatabaseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static com.advancedJava.DatabaseFinal.entities.Diagnosis.CARDIAC;
import static com.advancedJava.DatabaseFinal.entities.RoomType.ICU;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class FinalDatabaseServiceTest {

    @Autowired
    private FinalDatabaseService finalDatabaseService;

    @Test
    void testDeleteHospitalRoomKeepsPatient() {
        PatientVitals patient = finalDatabaseService.saveNewPatient(new PatientVitals("John", "Joe", "A",
                "000-00-0000", 23, 65.0, 160.0, "01/01/2000", "chest pain", CARDIAC));
        Hospital room = finalDatabaseService.saveNewHospitalRoom(new Hospital(patient.getId(), ICU, 7));

        finalDatabaseService.deleteHospitalRoom(room.getId());

        assertTrue(finalDatabaseService.getHospitalRoomById(room.getId()).isEmpty());
        assertTrue(finalDatabaseService.getPatientByPatientId(patient.getId()).isPresent());
    }
}
