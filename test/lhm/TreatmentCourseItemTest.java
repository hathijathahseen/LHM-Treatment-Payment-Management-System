/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TreatmentCourseItemTest {

    private TreatmentType operation;
    private TreatmentType medicine;
    private TreatmentType consultation;
    private TreatmentCourseItem operationItem;
    private TreatmentCourseItem medicineItem;
    private TreatmentCourseItem consultationItem;

    @Before
    public  void setUp() {
        operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        medicine=new Medicine(2,"Medicine",100.0,"General",null);
        consultation=new Consultation(3,"Basic health check up",150.0,"General",null);
        
        operationItem=new TreatmentCourseItem(1,1,200.0,operation);
        medicineItem=new TreatmentCourseItem(2,2,100.0,medicine);
        consultationItem=new TreatmentCourseItem(3,2,150.0,consultation);
      
    }
    @Test
    public void testCalculateSubtotalForOperation(){
        assertEquals(200.0,operationItem.calculateSubtotal(),0.0);
    }
    @Test
    public void testCalculateSubtotalForMedicine(){
        assertEquals(200.0,medicineItem.calculateSubtotal(),0.0);
    }
    @Test
    public void testCalculateSubtotalForConsultation(){
        assertEquals(300.0,consultationItem.calculateSubtotal(),0.0);
    }
    @Test
    public void testGetTreatmentType(){
        assertSame(operation,operationItem.getTreatmentType());
        assertSame(medicine,medicineItem.getTreatmentType());
        assertSame(consultation,consultationItem.getTreatmentType());
    }
    @Test
    public void testGetCourse_Item_Id(){
        assertEquals(1,operationItem.getCourse_Item_Id());
        assertEquals(2,medicineItem.getCourse_Item_Id());
        assertEquals(3,consultationItem.getCourse_Item_Id());
    }
    @Test
    public void testGetQuantity(){
        assertEquals(1,operationItem.getQuantity());
        assertEquals(2,medicineItem.getQuantity());
        assertEquals(2,consultationItem.getQuantity());
    }
    @Test
    public void testGetAgreed_Unit_Cost(){
        assertEquals(200.0,operationItem.getAgreed_Unit_Cost(),0.0);
        assertEquals(100.0,medicineItem.getAgreed_Unit_Cost(),0.0);
        assertEquals(150.0,consultationItem.getAgreed_Unit_Cost(),0.0);
    }
    @Test
    public void testNullTreatmentType(){
        TreatmentCourseItem item=new TreatmentCourseItem(1,1,100.0,null);
        assertNull(item.getTreatmentType());
    }
    @Test
    public void testInvalidQuantity(){
        TreatmentCourseItem item=new TreatmentCourseItem(1,0,100.0,medicine);
        assertEquals(0,item.getQuantity());
        assertEquals(0.0,item.calculateSubtotal(),0.0);
    }
    @Test
    public void testNegativeUnitCost(){
        TreatmentCourseItem item=new TreatmentCourseItem(1,1,-100.0,medicine);
        assertEquals(0.0,item.getAgreed_Unit_Cost(),0.0);
        assertEquals(0.0,item.calculateSubtotal(),0.0);
    }
}
