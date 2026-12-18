/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class MedicineTest {
    private Medicine instance;
    @Before
    public void setUp() {
        instance=new Medicine(2,"Medicine",100.0,"General",null);
    }
    @Test
    public void testCalculateItemCost() {
        double result = instance.calculateItemCost();
        assertEquals(100.0, result, 0.0);
    }
    @Test
    public void testGetMedicineCategory() {
        assertEquals("General",instance.getMedicineCategory());
    }
    
}
