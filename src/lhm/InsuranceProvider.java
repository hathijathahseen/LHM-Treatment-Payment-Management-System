/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

public class InsuranceProvider {
    private int provider_Id;
    private String provider_Name;
    private String contact_Number;
    
    public InsuranceProvider(int provider_Id, String provider_Name, String contact_Number){
        this.provider_Id=provider_Id;
        this.provider_Name=provider_Name;
        this.contact_Number=contact_Number;
    }
    public boolean validatePolicy(String policy_Number){
        return policy_Number!=null&& !policy_Number.isBlank()&&policy_Number.startsWith("POL-");
    }
    public boolean authorizePayment(String policy_Number, double amount){
        return validatePolicy(policy_Number)&&amount>=0;
    }
    public int getProvider_Id(){return provider_Id;}
    public String getProvider_Name(){return provider_Name;}
    public String getContact_Number(){return contact_Number;}
}
