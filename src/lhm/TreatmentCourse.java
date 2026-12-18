/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.List;

public class TreatmentCourse {
    private int course_Id;
    private double estimated_Cost;
    private double final_Cost;
    private String status;
    
    private final List<TreatmentCourseItem> treatmentItems;
    
    private Client client;
public TreatmentCourse(int course_Id, double estimated_Cost, String status,
        List<TreatmentCourseItem> treatmentItems, Client client){
    this.course_Id=course_Id;
    this.estimated_Cost=estimated_Cost;
    this.status=status;
    if(treatmentItems==null||treatmentItems.isEmpty()){
         System.out.println("A treatment course must contain atleast one item");
         this.treatmentItems=new ArrayList<>();
    }else{
         this.treatmentItems=new ArrayList<>(treatmentItems);
    }
    if(client==null){
         System.out.println("A treatment course must belong to a client");
    }
    this.client=client;
}
public java.util.List<TreatmentCourseItem> getTreatmentDetails(){
    return new ArrayList<>(treatmentItems);
}
public void updateFinalCost(double baseCost){
    if(baseCost<0){
        System.out.println("Cost cannot be negative");
        return;
    }
        this.final_Cost=baseCost;
}
public int getCourse_Id(){return course_Id;}
public double getEstimated_Cost(){return estimated_Cost;}
public double getFinal_Cost(){return final_Cost;}
public String getStatus(){return status;}
public Client getClient(){return client;}
public void setStatus(String status){this.status=status;}
}
