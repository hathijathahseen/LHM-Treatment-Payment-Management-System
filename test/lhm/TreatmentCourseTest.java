/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package lhm;

import java.util.List;
import java.util.ArrayList;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TreatmentCourseTest {
    private TreatmentCourse course101;
    private TreatmentCourse course102;
    private Client client;
    private List<TreatmentCourseItem> items101;
    private List<TreatmentCourseItem> items102;
    
    @Before
    public void setUp(){
        client =new Client(1,"Tomies","0502832783");
        
        TreatmentType operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        TreatmentType medicine=new Medicine(2,"Medicine",100.0,"General",null);
        TreatmentType consultation=new Consultation(3,"Basic health check up",150.0,"General",null);
        
        items101=new ArrayList<>();
        items101.add(new TreatmentCourseItem(1,1,200.0,operation));
        items101.add(new TreatmentCourseItem(2,2,100.0,medicine));
        course101=new TreatmentCourse(101,400.0,"Pending",items101,client);
        items102=new ArrayList<>();
        items102.add(new TreatmentCourseItem(2,2,100.0,medicine));
        items102.add(new TreatmentCourseItem(3,2,150.0,consultation));
        course102=new TreatmentCourse(102,500.0,"Pending",items102,client);
    }
    @Test
    public void testGetTreatmentDetails(){
        assertEquals(2,course101.getTreatmentDetails().size());
        assertEquals(2,course102.getTreatmentDetails().size());
    }
    @Test
    public void testUpdateFinalCost(){
        course101.updateFinalCost(300.0);
        course102.updateFinalCost(400.0);
        
        assertEquals(300.0,course101.getFinal_Cost(),0.0);
        assertEquals(400.0,course102.getFinal_Cost(),0.0);
    }
    @Test
    public void testUpdateFinalCostNegative(){
        course101.updateFinalCost(-100.0);
        assertEquals(0.0,course101.getFinal_Cost(),0.0);
    }
    @Test
    public void testGetCourse_Id(){
        assertEquals(101,course101.getCourse_Id());
        assertEquals(102,course102.getCourse_Id());
    }
    @Test
    public void testGetEstimated_Cost(){
        assertEquals(400.0,course101.getEstimated_Cost(),0.0);
        assertEquals(500.0,course102.getEstimated_Cost(),0.0);
    }
    @Test
    public void testGetFinal_Cost(){
        assertEquals(0.0,course101.getFinal_Cost(),0.0);
        assertEquals(0.0,course102.getFinal_Cost(),0.0);
    }
    @Test
    public void testGetStatus(){
        assertEquals("Pending",course101.getStatus());
        assertEquals("Pending",course102.getStatus());
    }
    @Test
    public void testGetClient(){
        assertSame(client,course101.getClient());
        assertSame(client,course102.getClient());
    }
    @Test
    public void testSetStatus(){
        course101.setStatus("Completed");
        assertEquals("Completed",course101.getStatus());
    }
    @Test
    public void testConstructorWithNullTreatmentItems(){
        TreatmentCourse course=new TreatmentCourse(103,0.0,"Pending",null,client);
        assertNotNull(course.getTreatmentDetails());
        assertEquals(0,course.getTreatmentDetails().size());
    }
    @Test
    public void testConstructorWithEmptyTreatmentItems(){
        TreatmentCourse course=new TreatmentCourse(103,0.0,"Pending",new ArrayList<TreatmentCourseItem>()
                ,client);
        assertEquals(0,course.getTreatmentDetails().size());
    }
    @Test
    public void testConstructorWithNullClient(){
        TreatmentCourse course=new TreatmentCourse(103,0.0,"Pending",items101,null);
        assertNull(course.getClient());
    }
}
