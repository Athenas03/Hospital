package com.advancedJava.DatabaseFinal;

import com.advancedJava.DatabaseFinal.entities.DietitianInfo;
import com.advancedJava.DatabaseFinal.entities.PatientVitals;
import com.advancedJava.DatabaseFinal.expections.BadDietitianInfoRequest;
import com.advancedJava.DatabaseFinal.services.DietitianInfoService;
import com.advancedJava.DatabaseFinal.services.FinalDatabaseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class DietitianInfoTests {

    private FinalDatabaseService finalDatabaseService;
    private DietitianInfoService dietitianInfoService;
    private DietitianInfo dietitianInfo;

    @BeforeEach
    public void setUp() {
        finalDatabaseService = mock(FinalDatabaseService.class);
        dietitianInfoService = new DietitianInfoService(finalDatabaseService);
        dietitianInfo = new DietitianInfo(1L, 120.0, 5.0, "arm", "yes", "Athena S");
        when(finalDatabaseService.saveNewDietitianInfo(any())).thenAnswer(call -> call.getArgument(0));
    }

    @Test
    public void testAddDietitianInfo() throws BadDietitianInfoRequest {
        when(finalDatabaseService.getPatientByPatientId(1L)).thenReturn(Optional.of(new PatientVitals()));

        assertSame(dietitianInfo, dietitianInfoService.addNewDietitianInfo(dietitianInfo));
    }

    @Test
    public void testAddDietitianInfoForUnknownPatient() {
        when(finalDatabaseService.getPatientByPatientId(1L)).thenReturn(Optional.empty());

        assertThrows(BadDietitianInfoRequest.class, () -> dietitianInfoService.addNewDietitianInfo(dietitianInfo));
        verify(finalDatabaseService, never()).saveNewDietitianInfo(any());
    }

    @Test
    public void testGetAllDietitians() {
        when(finalDatabaseService.getAllDietitians()).thenReturn(List.of(dietitianInfo));

        assertEquals(1, dietitianInfoService.getAllDietitians().size());
    }

    @Test
    public void testGetDietitianById() {
        when(finalDatabaseService.getDietitianById(1L)).thenReturn(Optional.of(dietitianInfo));

        assertSame(dietitianInfo, dietitianInfoService.getDietitianById(1L).orElse(null));
    }

    @Test
    public void testUpdateKeepsFieldsThatWereNotSent() throws BadDietitianInfoRequest {
        when(finalDatabaseService.getDietitianById(1L)).thenReturn(Optional.of(dietitianInfo));
        DietitianInfo changes = new DietitianInfo();
        changes.setDoctor("Dr. Smith");

        DietitianInfo updated = dietitianInfoService.updateDietitianInfo(changes, 1L);

        assertEquals("Dr. Smith", updated.getDoctor());
        assertEquals(1L, updated.getPatientID());
        assertEquals(120.0, updated.getCurrentWeight());
        assertEquals(5.0, updated.getWeightChange());
        assertEquals("arm", updated.getWoundLocation());
        assertEquals("yes", updated.getTubeFeeding());
    }

    @Test
    public void testUpdateWeightCalculatesChange() throws BadDietitianInfoRequest {
        when(finalDatabaseService.getDietitianById(1L)).thenReturn(Optional.of(dietitianInfo));
        DietitianInfo changes = new DietitianInfo();
        changes.setCurrentWeight(115.0);

        DietitianInfo updated = dietitianInfoService.updateDietitianInfo(changes, 1L);

        assertEquals(115.0, updated.getCurrentWeight());
        assertEquals(-5.0, updated.getWeightChange());
    }
}
