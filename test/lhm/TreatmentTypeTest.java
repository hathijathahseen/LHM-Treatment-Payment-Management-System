/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TreatmentTypeTest {
    private TreatmentType operation;
    private TreatmentType medicine;
    private TreatmentType consultation;
    private TestPaymentMechanism paymentMechanism;
    
    @Before 
    public void setUp(){
        operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        medicine=new Medicine(2,"Medicine",100.0,"General",null);
        consultation=new Consultation(3,"Basic health check up",150.0,"General",null);
        paymentMechanism= new TestPaymentMechanism(true);
    }
    @Test
    public void testGetTreatmentDetails(){
        assertEquals(1,operation.getItemId());
        assertEquals("Dental Operation",operation.getItemName());
        assertEquals(200.0,operation.getUnitCost(),0.001);
        
        assertEquals(2,medicine.getItemId());
        assertEquals("Medicine",medicine.getItemName());
        assertEquals(100.0,medicine.getUnitCost(),0.001);
        
        assertEquals(3,consultation.getItemId());
        assertEquals("Basic health check up",consultation.getItemName());
        assertEquals(150.0,consultation.getUnitCost(),0.001);
    }
    @Test
    public void testSetPaymentMechanism(){
        operation.setPaymentMechanism(paymentMechanism);
        assertTrue(operation.processPayment(200.0));
    }
    @Test
    public void testProcessPaymentSuccessfully(){
        operation.setPaymentMechanism(paymentMechanism);
        assertTrue(operation.processPayment(200.0));   
    }
    @Test
    public void testProcessPaymentWithNegativeAmount(){
        operation.setPaymentMechanism(paymentMechanism);
        assertFalse(operation.processPayment(-100.0));
    }
    @Test
    public void testProcesPaymentWithPaymentMechanism(){
        assertFalse(operation.processPayment(200.0));
    }
    @Test
    public void testProcessPaymentWithFailedPayment(){
        TestPaymentMechanism failedMechanism= new TestPaymentMechanism(false);
        operation.setPaymentMechanism(failedMechanism);
        assertFalse(operation.processPayment(200.0));
    }
    @Test
    public void testProcessPaymentWithZeroAmount(){
        operation.setPaymentMechanism(paymentMechanism);
        assertTrue(operation.processPayment(0.0));
    }
    private static class TestPaymentMechanism implements PaymentMechanism{
        private boolean paymentResult;
        public TestPaymentMechanism(boolean paymentResult){
            this.paymentResult=paymentResult;
        }
        @Override
        public boolean processPayment(double amount){
            return paymentResult;
        }
    }
}
