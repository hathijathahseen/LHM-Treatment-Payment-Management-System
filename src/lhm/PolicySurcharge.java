/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.List;

public class PolicySurcharge {
    private int surcharge_Id;
    private double surcharge_Rate;
    private String description;
    
    private final List<TreatmentType> applicableTreatmentTypes;
    private final InsurancePolicy policy;
    
    public PolicySurcharge(int surcharge_Id, double surcharge_Rate, String description,
            List<TreatmentType>applicableTreatmentTypes, InsurancePolicy policy){
            this.surcharge_Id=surcharge_Id;
            if(surcharge_Rate<0){
                System.out.println("Surcharge rate cannot be negative");
            }else{
            this.surcharge_Rate=surcharge_Rate;}
            if(applicableTreatmentTypes==null){
                 System.out.println("Applicable treatment types are required");
                 this.applicableTreatmentTypes=new ArrayList<>();
            }else{
                List<TreatmentType> validTypes=new ArrayList<>();
            for(TreatmentType type: applicableTreatmentTypes){
                if(type==null){
                    System.out.println("Treatment type cannot be null");}
                else{
                    validTypes.add(type);}
            }
            this.applicableTreatmentTypes=validTypes;
            }
            if(policy==null){
                System.out.println("Insurance policy is required");}
            this.description=description;
            this.policy=policy;
        }
    boolean appliesTo(TreatmentType type){
        return applicableTreatmentTypes.contains(type);}
    
    public double calculateSurcharge(double cost){
        if(cost<0||surcharge_Rate<0){
            System.out.println("Invalid surcharge calculation");
            return 0.0;
        }
        return cost*surcharge_Rate;
        }
    
    public int getSurcharge_Id(){return surcharge_Id;}
    public double getSurcharge_Rate(){return surcharge_Rate;}
    public String getDescription(){return description;}
    public InsurancePolicy getPolicy(){return policy;}
}
