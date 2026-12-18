/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

public class TreatmentCourseItem {
    private int course_Item_Id;
    private int quantity;
    private double agreed_Unit_Cost; 
    
    private TreatmentType treatmentType;
    
    public TreatmentCourseItem(int course_Item_Id, int quantity, double agreed_Unit_Cost, 
            TreatmentType treatmentType){
        this.course_Item_Id=course_Item_Id;
        if(quantity<=0){
             System.out.println("Treatment quantity must be greater than zero");
        }else{
            this.quantity=quantity;
        }
        if(agreed_Unit_Cost<0){
             System.out.println("Agreed unit cost cannot be negative");
        }
        else{
            this.agreed_Unit_Cost=agreed_Unit_Cost;
        }
        if(treatmentType==null){
             System.out.println("Treatment type is required");
        }
        this.treatmentType=treatmentType;
    }
    public double calculateSubtotal(){
        if(quantity <=0||agreed_Unit_Cost<0||treatmentType==null){
            System.out.println("Invalid treatmentitem details");
            return 0.0;
        }
        return quantity*agreed_Unit_Cost;
    }
    
    public TreatmentType getTreatmentType(){
        return treatmentType;
    }
    public int getCourse_Item_Id(){
        return course_Item_Id;}
    public int getQuantity(){
    return quantity;}
    public double getAgreed_Unit_Cost(){
    return agreed_Unit_Cost;}
}

