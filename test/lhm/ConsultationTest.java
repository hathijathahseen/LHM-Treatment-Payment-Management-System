/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ConsultationTest {
    private Consultation instance;
    @Before
    public void setUp() {
        instance=new Consultation(3,"Basic health check up",150.0,"General",null);
    }
    @Test
    public void testCalculateItemCost() {
        double result = instance.calculateItemCost();
        assertEquals(150.0, result, 0.0);
    }

    @Test
    public void testGetConsultationCategory() {
        assertEquals("General",instance.getConsultationCategory());
    }
}
