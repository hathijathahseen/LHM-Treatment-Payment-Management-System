/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PolicySurchargeTest {
    private PolicySurcharge surcharge;
    private InsurancePolicy policy;
    private InsuranceProvider provider;
    private TreatmentType medicine;
    private TreatmentType operation;
    private TreatmentType consultation;
    private List<TreatmentType> applicableTypes;
    @Before
    public void setUp(){
        provider=new InsuranceProvider(1,"Privider A","0501234567");
        policy=new InsurancePolicy(10,"POL-1010",1000.0,"Active",new ArrayList<PolicySurcharge>(),provider);
        operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        medicine=new Medicine(2,"Medicine",100.0,"General",null);
        consultation=new Consultation(3,"Basic health check up",150.0,"General",null);
        applicableTypes=new ArrayList<>();
        applicableTypes.add(medicine);
        surcharge=new PolicySurcharge(1,0.05,"Medicine surcharge",applicableTypes,policy);
    }
    @Test
    public void testAppliesToMedicine(){
        assertTrue(surcharge.appliesTo(medicine));
    }
    @Test
    public void testAppliesToOperation(){
        assertFalse(surcharge.appliesTo(operation));
    }
    @Test
    public void testAppliesToConsultation(){
        assertFalse(surcharge.appliesTo(consultation));
    }
    @Test
    public void testAppliesToNull(){
        assertFalse(surcharge.appliesTo(null));
    }
    @Test
    public void testCalculateSurcharge(){
        assertEquals(5.0,surcharge.calculateSurcharge(100.0),0.0);
    }
    @Test
    public void testCalculateSurchargeNegativeCost(){
        assertEquals(0.0,surcharge.calculateSurcharge(-100.0),0.0);
    }
    @Test
    public void testGetSurcharge_Id(){
        assertEquals(1,surcharge.getSurcharge_Id());
    }
    @Test
    public void testGetSurcharge_Rate(){
        assertEquals(0.05,surcharge.getSurcharge_Rate(),0.0);
    }
    @Test
    public void testGetDescription(){
        assertEquals("Medicine surcharge",surcharge.getDescription());
    }
    @Test
    public void testGetPolicy(){
        assertSame(policy,surcharge.getPolicy());
    }
    @Test
    public void testNegativeSurchargeRate(){
        PolicySurcharge invalidSurcharge=new PolicySurcharge(2,-0.05,"Invalid surcharge",
                applicableTypes,policy);
        assertEquals(0.0,invalidSurcharge.getSurcharge_Rate(),0.0);
    }
    @Test
    public void testNullApplicableTreatmentType(){
        PolicySurcharge invalidSurcharge=new PolicySurcharge(2,0.05,"Medicine surcharge",null,policy);
        assertNotNull(invalidSurcharge);
    }
    @Test
    public void testNullTreatmentType(){
        List<TreatmentType> invalidTypes=new ArrayList<>();
        invalidTypes.add(null);
        PolicySurcharge invalidSurcharge=new PolicySurcharge(2,0.05,"Invalid surcharge",invalidTypes,policy);
        assertTrue(invalidSurcharge.appliesTo(null)==false);
    }
    @Test
    public void testNullPolicy(){
       PolicySurcharge invalidSurcharge=new PolicySurcharge(2,0.05,"Medicine surcharge",applicableTypes,null);
       assertNotNull(invalidSurcharge);
    }
}
