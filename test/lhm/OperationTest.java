/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class OperationTest {
    private Operation instance;
    @Before
    public void setUp() {
        instance=new Operation(1,"Dental Operation",200.0,"Dental",null);
    }
    @Test
    public void testCalculateItemCost() {
        double result = instance.calculateItemCost();
        assertEquals(200.0, result, 0.0);
    }
    @Test
    public void testGetOperationCategory() {
        assertEquals("Dental", instance.getOperationCategory());
    }
}
