/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TreatmentPaymentSystemTest {
    private TreatmentPaymentSystem system;
    private TreatmentCostCalculator calculator;
    private Client client;
    private TreatmentCourse course;
    private InsuranceProvider provider;
    private InsurancePolicy policy;
    private Client_Payment clientPayment;
    private Insurance_Payment insurancePayment;
    
    @Before
    public void setUp(){
        client=new Client(1,"Tomies","05028322783");
        TreatmentType operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        TreatmentType medicine=new Medicine(2,"Medicine",100.0,"General",null);
        List<TreatmentCourseItem> items=new ArrayList<>();
        items.add(new TreatmentCourseItem(1,1,200.0,operation));
        items.add(new TreatmentCourseItem(2,1,100.0,medicine));
        
        course=new TreatmentCourse(101,300.0,"Pending",items,client);
        provider=new InsuranceProvider(1,"Provider A","0501234567");
        List<PolicySurcharge>surcharges=new ArrayList<>();
        policy=new InsurancePolicy(10,"POL-1010",1000.0,"Active",surcharges,provider);
        List<TreatmentType>applicableTypes=new ArrayList<>();
        applicableTypes.add(medicine);
        PolicySurcharge surcharge=new PolicySurcharge(1,0.05,"Medicine surcharge",applicableTypes,policy);
        surcharges.add(surcharge);
        clientPayment=new Client_Payment(501,client);
        insurancePayment=new Insurance_Payment(502,client,policy,provider);
        calculator=new TreatmentCostCalculator();
        Map<Integer, TreatmentCourse>courses=new HashMap<>();
        courses.put(101,course);
        
        Map<Integer, InsurancePolicy>policies=new HashMap<>();
        policies.put(10,policy);
        
        Map<Integer, InsuranceProvider>providers=new HashMap<>();
        providers.put(10,provider);
        
        system=new TreatmentPaymentSystem(calculator,courses,policies,providers);
    }
    @Test
    public void testSelectAlternativePayment(){
        system.selectAlternativePayment(clientPayment);
        assertNotNull(clientPayment);
    }
    @Test
    public void testProvidePolicyDetails(){
        client.selectPaymentMethod(insurancePayment);
        system.providePolicyDetails(10);
        assertTrue(system.processTreatmentPayment(101));
        assertEquals("Successful",insurancePayment.getStatus());
    }
    @Test
    public void testSuccessfulClientPaymentThroughBridge(){
        client.selectPaymentMethod(clientPayment);
        boolean result=system.processTreatmentPayment(101);
        assertTrue(result);
        assertEquals("Successful",clientPayment.getStatus());
        assertEquals(300.0,clientPayment.getAmount(),0.001);
        assertEquals("Successful",course.getStatus());
        assertSame(clientPayment,system.getRecordedPaymentMethod(101));
    }
    @Test
    public void testSuccessfulInsurancePaymentThroughBridge(){
        client.selectPaymentMethod(insurancePayment);
        system.providePolicyDetails(10);
        boolean result=system.processTreatmentPayment(101);
        assertTrue(result);
        assertEquals("Successful",insurancePayment.getStatus());
        assertEquals(305.0,insurancePayment.getAmount(),0.001);
        assertEquals("Successful",course.getStatus());
        assertSame(insurancePayment,system.getRecordedPaymentMethod(101));
    }
    @Test
    public void testInvalidPolicyUsesAlternativeClientPayment(){
        client.selectPaymentMethod(insurancePayment);
        system.selectAlternativePayment(clientPayment);
        system.providePolicyDetails(99);
        boolean result=system.processTreatmentPayment(101);
        assertTrue(result);
        assertEquals("Successful",clientPayment.getStatus());
        assertEquals(300.0,clientPayment.getAmount(),0.001);
        assertEquals("Successful",course.getStatus());
    }
    @Test
    public void testPaymentAuthorizationFailure(){
        InsuranceProvider invalidProvider= new InsuranceProvider(2,"Provider B","0501111111");
        InsurancePolicy invalidPolicy=new InsurancePolicy(11,"INVALID-1010",1000.0,"Active",
                new ArrayList<>(),invalidProvider);
        Insurance_Payment payment=new Insurance_Payment(503,client,invalidPolicy,invalidProvider);
        boolean result=payment.processPayment(300.0);
        assertFalse(result);
        assertEquals("Failed",payment.getStatus());
    }
    @Test
    public void testProcessTreatmentPaymentWithInvalidCourse(){
        boolean result=system.processTreatmentPayment(999);
        assertFalse(result);
    }
    
    @Test
    public void testProcessTreatmentPaymentWithoutPaymentMethod(){
        boolean result=system.processTreatmentPayment(101);
        assertFalse(result);
    }
    @Test
    public void testRetrieveTreatmentItems() {
        List<TreatmentCourseItem> result = system.retrieveTreatmentItems(101);
        assertEquals(2,result.size());
    }
    @Test
    public void testRetrieveTreatmentItemsWithInvalidCourse() {
        List<TreatmentCourseItem> result = system.retrieveTreatmentItems(999);
        assertTrue(result.isEmpty());
    }
}
