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

public class TreatmentCostCalculatorTest {
    private TreatmentCostCalculator calculator;
    private Client client;
    private TreatmentCourse course;
    private InsuranceProvider provider;
    private InsurancePolicy policy;
    private PolicySurcharge surcharge;
    @Before
    public void setUp(){
        calculator=new TreatmentCostCalculator();
        client= new Client(1,"Tomies","0502832783");
        TreatmentType operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        TreatmentType medicine=new Medicine(2,"Medicine",100.0,"General",null);
        TreatmentType consultation=new Consultation(3,"Basic health check up",150.0,"General",null);
        
        List<TreatmentCourseItem> items=new ArrayList<>();
        items.add(new TreatmentCourseItem(1,1,100.0,medicine));
        items.add(new TreatmentCourseItem(2,2,150.0,consultation));
        
        course=new TreatmentCourse(102,400.0,"Pending",items,client);
        provider=new InsuranceProvider(1,"Provider A","0501234567");
        List<PolicySurcharge>surcharges=new ArrayList<>();
        policy=new InsurancePolicy(10,"POL-1010",1000.0,"Active",surcharges,provider);
        List<TreatmentType> applicableTypes=new ArrayList<>();
        applicableTypes.add(medicine);
        surcharge=new PolicySurcharge(1,0.05,"Medicine surcharge",applicableTypes,policy);
        surcharges.add(surcharge);
    }
    @Test
    public void testCalculateBaseCost(){
        double result=calculator.calculateBaseCost(course);
        assertEquals(400.0,result,0.0001);
    }
    @Test
    public void testCalculateBaseCostWithNullCourse(){
        double result=calculator.calculateBaseCost(null);
        assertEquals(0.0,result,0.0001);
    }
    @Test
    public void testCalculateInsuranceCost(){
        double result=calculator.calculateInsuranceCost(course,policy);
        assertEquals(405.0,result,0.0001);
    }
    @Test
    public void testCalculateInsuranceCostWithNullCourse(){
        double result=calculator.calculateInsuranceCost(null,policy);
        assertEquals(0.0,result,0.0001);
    }
    @Test
    public void testCalculateInsuranceCostWithNullPolicy(){
        double result=calculator.calculateInsuranceCost(course,null);
        assertEquals(0.0,result,0.0001);
    }
    @Test 
    public void testApplySurcharge(){
        double result=calculator.applySurcharge(100.0,surcharge);
        assertEquals(105.0,result,0.0001);
    }
    @Test
    public void testCalculateAdjustedAmount(){
        double result=calculator.calculateAdjustedAmount(100.0,5.0);
        assertEquals(105.0,result,0.0001);
    }
    @Test
    public void testCalculateAdjustedAmountWithNegativeAmount(){
        double result=calculator.calculateAdjustedAmount(-100.0,5.0);
        assertEquals(-100.0,result,0.0001);
    }
    @Test
    public void testCalculateAdjustedAmountWithNegativeSurcharge(){
        double result=calculator.calculateAdjustedAmount(100.0,-5.0);
        assertEquals(100.0,result,0.0001);
    } 
}
