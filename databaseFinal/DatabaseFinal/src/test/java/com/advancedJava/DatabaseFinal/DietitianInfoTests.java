package com.advancedJava.DatabaseFinal;

import com.advancedJava.DatabaseFinal.entities.DietitianInfo;
import com.advancedJava.DatabaseFinal.expections.BadDietitianInfoRequest;
import com.advancedJava.DatabaseFinal.services.DietitianInfoService;
import com.advancedJava.DatabaseFinal.services.FinalDatabaseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class DietitianInfoTests {
    @Autowired
    public DietitianInfoService dietitianInfoService;
    @Autowired
    public DietitianInfo dietitianInfo;

    @Mock
    public FinalDatabaseService finalDatabaseService;

    @BeforeEach
    public void setUp(){
        dietitianInfo= new DietitianInfo();
        dietitianInfo.setCurrentWeight(120.0);
        dietitianInfo.setWeightChange(5.0);
        dietitianInfo.setWoundLocation("arm");
        dietitianInfo.setTubeFeeding("yes");
        dietitianInfo.setDoctor("Athena S");

    }
    @Test
    public void testAddDietitianInfo() {
        try {
            DietitianInfo addedDietitianInfo = dietitianInfoService.addNewDietitianInfo(dietitianInfo);
            assertNotNull(addedDietitianInfo);
            assertNotNull(addedDietitianInfo.getId());
            assertEquals(120L, addedDietitianInfo.getCurrentWeight());
            assertEquals(20L, addedDietitianInfo.getWeightChange());
            assertEquals("Head", addedDietitianInfo.getWoundLocation());
            assertEquals(true, addedDietitianInfo.getTubeFeeding());
            assertEquals("John Doe", addedDietitianInfo.getDoctor());
        } catch (BadDietitianInfoRequest e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testGetAllDietitians(){
        List<DietitianInfo> allDietitians= dietitianInfoService.getAllDietitians();
        assertNotNull(allDietitians);
    }
    @Test
    public void testGetDietitianById(){
        List<DietitianInfo> allDietitianInfo = dietitianInfoService.getAllDietitians();
        assertNotNull(allDietitianInfo);
    }

}
