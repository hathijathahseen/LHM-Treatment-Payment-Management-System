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

public class InsurancePolicyTest {
    private InsurancePolicy policy;
    private InsuranceProvider provider;
    private List<PolicySurcharge> surcharges;
    
    @Before
    public void setUp(){
        provider=new InsuranceProvider(1,"Provider A","0501234567");
        surcharges=new ArrayList<>();
        policy=new InsurancePolicy(10,"POL-1010",1000.0,"Active",surcharges,provider);
    }
    @Test
    public void testValidatePolicyWithMedicine(){
        TreatmentType medicine=new Medicine(2,"Medicine",100.0,"General",null);
        assertTrue(policy.validatePolicy(medicine,500.0));
    }
    @Test
    public void testValidatePolicyWithOperation(){
        TreatmentType operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        assertTrue(policy.validatePolicy(operation,500.0));
    }
    @Test
    public void testValidatePolicyWithConsultation(){
        TreatmentType consultation=new Consultation(3,"Basic health check up",150.0,"General",null);
        assertTrue(policy.validatePolicy(consultation, 500.0));
    }
    @Test
    public void testValidatePolicyInactive(){
        InsurancePolicy inactivePolicy=new InsurancePolicy(11,"POL-1011",1000.0,"Inactive",
                surcharges,provider);
        TreatmentType medicine=new Medicine(2,"Medicine",100.0,"General",null);
        assertFalse(inactivePolicy.validatePolicy(medicine, 500.0));
    } 
    @Test
    public void testValidatePolicyExceedsCoverage(){
        TreatmentType medicine=new Medicine(2,"Medicine",100.0,"General",null);
        assertFalse(policy.validatePolicy(medicine,1200.0));
    }
    
    @Test
    public void testValidatePolicyNegativeCost(){
        TreatmentType medicine=new Medicine(2,"Medicine",100.0,"General",null);
        assertFalse(policy.validatePolicy(medicine,-100.0));
    }
    @Test
    public void testValidatepolicyNullTreatmentType(){
        assertFalse(policy.validatePolicy(null, 500.0));
    }
    @Test
    public void testGetPolicy_Id(){
        assertEquals(10,policy.getPolicy_Id());
    }
    @Test
    public void testGetPolicyNumber(){
        assertEquals("POL-1010",policy.getPolicyNumber());
    }
    @Test
    public void testGetCoverage_Limit(){
        assertEquals(1000.0,policy.getCoverage_Limit(),0.0);
    }
    @Test
    public void testGetStatus(){
        assertEquals("Active",policy.getStatus());
    }
    @Test
    public void testGetSurcharge(){
        assertNotNull(policy.getSurcharge());
        assertEquals(0,policy.getSurcharge().size());
    }
    @Test
    public void testGetProvider(){
        assertSame(provider,policy.getProvider());
    }
    @Test
    public void testNegativeCoverageLimit(){
        InsurancePolicy negativePolicy=new InsurancePolicy(12,"POL-1012",-500.0,"Active",surcharges,provider);
        assertEquals(0.0,negativePolicy.getCoverage_Limit(),0.0);
    }
    @Test
    public void testNullProvider(){
        InsurancePolicy invalidPolicy=new InsurancePolicy(13,"POL-1013",1000.0,"Active",surcharges,null);
        assertNull(invalidPolicy.getProvider());
    }
    @Test
    public void testNullSurchargeList(){
        InsurancePolicy invalidPolicy=new InsurancePolicy(14,"POL-1014",1000.0,"Active",null,provider);
        assertNotNull(invalidPolicy.getSurcharge());
        assertEquals(0,invalidPolicy.getSurcharge().size());
    }
    @Test
    public void testNullSurchargeItem(){
        List<PolicySurcharge> invalidSurcharges=new ArrayList<>();
        invalidSurcharges.add(null);
        InsurancePolicy invalidPolicy=new InsurancePolicy(15,"POL-1015",1000.0,"Active",invalidSurcharges,provider);
        assertEquals(1,invalidPolicy.getSurcharge().size());
        assertNull(invalidPolicy.getSurcharge().get(0));
    }
}
