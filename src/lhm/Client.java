/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;
public class Client {
    private int client_Id;
    private String client_Name;
    private String contact_Number;
    private TreatmentPaymentSystem paymentSystem;
    
    private PaymentMechanism selectedPaymentMethod;
    
    public Client(int client_Id, String client_Name, String contact_Number){
        this.client_Id=client_Id;
        this.client_Name=client_Name;
        this.contact_Number=contact_Number;
    }
    public boolean processTreatmentPayment(int course_Id){
        if(paymentSystem==null){
            System.out.println("Payment system is not connected");
            return false;
        }
        return paymentSystem.processTreatmentPayment(course_Id);
    }
    public boolean confirmTreatmentCost(double amount){
        if(amount<0){
            System.out.println("The treatment cost os invalid");
            return false;
        }
        System.out.println("Client confirmed the treatment cost "+ amount);
        return true;
    }
    public void selectPaymentMethod(PaymentMechanism method){
        if(method==null){
            System.out.println("Please select a valid payment method");
            return;
        }
        selectedPaymentMethod=method;
        System.out.println("Client selected "+ method.getClass().getSimpleName());
    }
    public void providePolicyDetails(int policy_Id){
         if(paymentSystem!=null){
             paymentSystem.providePolicyDetails(policy_Id);
            }
    }
    public void setPaymentSystem(TreatmentPaymentSystem paymentSystem){
        this.paymentSystem=paymentSystem;
    }
    public int getClient_Id(){return client_Id;}
    public String getClient_Name(){return client_Name;}
    public String getContact_Number(){return contact_Number;}
    public PaymentMechanism getSelectedPaymentMethod(){return selectedPaymentMethod;}
}
