/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import java.util.Date;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class Client_PaymentTest {
    private Client client;
    private Client_Payment instance;
    @Before
    public void setUp() {
        client=new Client(1,"Tomies","0502832783");
        instance=new Client_Payment(501,client);
    }
    @Test
    public void testInitialStatus() {
        assertEquals("Pending",instance.getStatus());
    }
    @Test
    public void testGetPaymentId() {
        assertEquals(501,instance.getPaymentId());
    }
    @Test
    public void testSuccessfulPayment(){
        boolean result=instance.processPayment(300.0);
        assertTrue(result);
        assertEquals(300.0,instance.getAmount(),0.0);
        assertEquals("Successful",instance.getStatus());
        assertNotNull(instance.getPaymentDate());
    }
    @Test
    public void testNegativePayment(){
        boolean result=instance.processPayment(-100.0);
        assertFalse(result);
        assertEquals("Failed",instance.getStatus());
    }
    @Test
    public void testZeroPayment(){
        boolean result=instance.processPayment(0.0);
        assertTrue(result);
        assertEquals(0.0,instance.getAmount(),0.0);
        assertEquals("Successful",instance.getStatus());
    }
    @Test
    public void testGetPaymentDate() {
        instance.processPayment(200.0);
        Date result=instance.getPaymentDate();
        assertNotNull(result);
    }
    @Test
    public void testGetAmount() {
        instance.processPayment(250.0);
        assertEquals(250.0, instance.getAmount(),0.0);
    }
}
