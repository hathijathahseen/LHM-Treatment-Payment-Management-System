/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

public abstract class TreatmentType {
    private int item_Id;
    private String item_Name;
    private double unit_Cost;
    
    private PaymentMechanism paymentMechanism;
    
    public TreatmentType(int item_Id, String item_Name, double unit_Cost, PaymentMechanism paymentMechanism){
        this.item_Id=item_Id;
        this.item_Name=item_Name;
        this.unit_Cost=unit_Cost;
        this.paymentMechanism=paymentMechanism;
    }
    public int getItemId(){
        return item_Id;
    }
    public String getItemName(){
        return item_Name;
    }
    public double getUnitCost(){
        return unit_Cost;
    }
    public void setPaymentMechanism(PaymentMechanism mechanism){
        this.paymentMechanism=mechanism;
    }
    public boolean processPayment(double amount){
        if(amount<0){
            System.out.println("Payment amount cannot be negative");
            return false;
        }
        if(paymentMechanism==null){
            System.out.println("Payment mechanism has not been selected");
            return false;
        }
        return paymentMechanism.processPayment(amount);
    }
}
 