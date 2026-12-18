/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.Date;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class Insurance_PaymentTest {
    private Client client;
    private InsuranceProvider provider;
    private InsurancePolicy policy;
    private Insurance_Payment instance;
    
    @Before
    public void setUp(){
        client=new Client(1,"Tomies","0502832783");
        provider=new InsuranceProvider(1,"Provider A","0501234567");
        policy=new InsurancePolicy(10,"POL-1010",1000.0,"Active",new ArrayList<PolicySurcharge>(),provider);
        instance=new Insurance_Payment(502,client,policy,provider);
    }
    @Test
    public void testInitialStatus(){
        assertEquals("Pending",instance.getStatus());
    }
    @Test
    public void testGetPaymentId(){
        assertEquals(502,instance.getPayment_Id());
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
    public void testGetPaymentDate(){
        instance.processPayment(200.0);
        Date result=instance.getPaymentDate();
        assertNotNull(result);
    }
    @Test
    public void testGetAmount(){
        instance.processPayment(250.0);
        assertEquals(250.0,instance.getAmount(),0.0);
    }
    @Test
    public void testNullPolicy(){
        Insurance_Payment invalidPayment= new Insurance_Payment(503,client,null,provider);
        assertFalse(invalidPayment.processPayment(300.0));
        assertEquals("Failed",invalidPayment.getStatus());
    }
    @Test
    public void testNullProvider(){
        Insurance_Payment invalidPayment=new Insurance_Payment(504,client,policy,null);
        assertEquals(504,invalidPayment.getPayment_Id());
    }
    
}
