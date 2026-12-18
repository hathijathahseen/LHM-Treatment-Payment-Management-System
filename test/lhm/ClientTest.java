/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package lhm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ClientTest {
    
    private Client client;
    @Before
    public void setUp(){
        client =new Client(1,"Tomies","0502832783");
    }
    @Test
    public void testProcessTreatmentPaymentWithoutPaymentSystem(){
        boolean result=client.processTreatmentPayment(101);
        assertFalse(result);
    }
    @Test
    public void testConfirmTreatmentCostValidAmount(){
        boolean result=client.confirmTreatmentCost(400.0);
        assertTrue(result);
    }
    @Test
    public void testConfirmTreatmentCostNegativeAmount(){
        boolean result=client.confirmTreatmentCost(-100.0);
        assertFalse(result);
    }
    @Test
    public void testGetClient_Id(){
        assertEquals(1,client.getClient_Id());
    }
    @Test
    public void testGetClient_Name(){
        assertEquals("Tomies",client.getClient_Name());
    }
    @Test
    public void testGetContact_Number(){
        assertEquals("0502832783",client.getContact_Number());
    }
    @Test
    public void testSelectPaymentMethodNull(){
        client.selectPaymentMethod(null);
        assertNull(client.getSelectedPaymentMethod());
    }
}
