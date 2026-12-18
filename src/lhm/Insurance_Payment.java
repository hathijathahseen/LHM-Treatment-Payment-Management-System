/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

import java.util.Date;

public class Insurance_Payment implements PaymentMechanism{
    private int payment_Id;
    private double amount;
    private Date paymentDate;
    private String status;
    private final InsurancePolicy policy;
    private final InsuranceProvider provider;
    
    private final Client client;

    public Insurance_Payment(int payment_Id,Client client, InsurancePolicy policy, 
            InsuranceProvider provider){
        if(policy==null){
             System.out.println("Insurance policy is required");
        }if(provider ==null){
             System.out.println("Insurance provider is required");
        }
        this.payment_Id=payment_Id;
        this.client=client;
        this.policy=policy;
        this.provider=provider;
        this.status="Pending";
    }
    @Override
    public boolean processPayment(double amount){
        if (policy ==null|| provider==null){
            System.out.println("Policy and provider are not available");
            status="Failed";
            return false;
        }
        boolean authorized =provider.authorizePayment(policy.getPolicyNumber(), amount);
        if (authorized){
            this.amount=amount;
            this.paymentDate=new Date();
            this.status="Successful";
            System.out.println("Insurance payment authorized");
            System.out.println("Payment amount: "+ this.amount);
            System.out.println("Payment status: "+ this.status);
            return true;
        }else{
        this.status="Failed";
            System.out.println("Insurance payment authorization failed");
            System.out.println("Payment status: "+this.status);
        return false;
        }
    }
    
    public int getPayment_Id(){return payment_Id;}
    public double getAmount(){return amount;}
    public Date getPaymentDate(){return paymentDate;}
    public String getStatus(){return status;}
}
