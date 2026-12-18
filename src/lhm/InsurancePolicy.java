/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.List;
public class InsurancePolicy {
    private int policy_Id;
    private String policy_Number;
    private double coverage_Limit;
    private String status;
    private final List<PolicySurcharge> surcharges;    
    private InsuranceProvider provider;
    
    public InsurancePolicy(int policy_Id, String policy_Number, double coverage_Limit, 
            String status,List<PolicySurcharge> surcharges, InsuranceProvider provider){
        this.policy_Id=policy_Id;
        this.policy_Number=policy_Number;
        
        if(coverage_Limit <0){
            System.out.println("Coverage limit cannot be neagative");
        }else{
            this.coverage_Limit=coverage_Limit;}
        if(provider==null){
            System.out.println("Insurance provider is required");
        }
        this.provider=provider;
        this.status=status;
        if(surcharges==null){
             System.out.println("Surcharge list cannot be null");
             this.surcharges=new ArrayList<>();
        }else{
        for(PolicySurcharge surcharge: surcharges){
            if(surcharge==null){
                System.out.println("surcharge cannot be null");
            }
        }
        this.surcharges=surcharges;
        }
    }
    
    public boolean validatePolicy(TreatmentType treatmentType, double treatmentCost){
        return treatmentType!=null && treatmentCost>=0
                &&"Active".equalsIgnoreCase(status)
                && treatmentCost<=coverage_Limit;
    }
    
    public int getPolicy_Id(){return policy_Id;}
    public String getPolicyNumber(){return policy_Number;}
    public double getCoverage_Limit(){return coverage_Limit;}
    public String getStatus(){return status;}
    public List<PolicySurcharge> getSurcharge(){return new ArrayList<>(surcharges);}
    public InsuranceProvider getProvider(){return provider;}
}
