/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

public class TreatmentCostCalculator {
public double calculateBaseCost(TreatmentCourse course){
    if(course==null){
        System.out.println("Treatment course is required");
        return 0.0;
    }
    double total=0.0;
    for(TreatmentCourseItem item: course.getTreatmentDetails()){
        total+= item.calculateSubtotal();
    }
    return total;
}    
public double calculateInsuranceCost(TreatmentCourse course, InsurancePolicy policy){
    if(course==null||policy==null){
        System.out.println("Course and insurance policy are required");
        return 0.0;
    }
    double total=0.0;
    for(TreatmentCourseItem item: course.getTreatmentDetails()){
        TreatmentType type=item.getTreatmentType();
        double itemAmount=item.calculateSubtotal();      
        for(PolicySurcharge surcharge: policy.getSurcharge()){
            if(surcharge.appliesTo(type)){
            itemAmount=applySurcharge(itemAmount, surcharge);
        }
        }
        total+=itemAmount;
    }
    return total;
}
public double applySurcharge(double cost, PolicySurcharge surcharge){
    return calculateAdjustedAmount(cost, surcharge.calculateSurcharge(cost));
}
public double calculateAdjustedAmount(double amount, double surcharge){
    if(amount<0||surcharge <0){
        System.out.println("Amount cannot be negative");
        return amount;
    }
    return amount+surcharge;}
}