/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

import java.util.Date;


public class Client_Payment implements PaymentMechanism{
    private int payment_Id;
    private double amount;
    private Date paymentDate;
    private String status;
    
    private final Client client;
    
    public Client_Payment(int payment_id, Client client){
        this.payment_Id=payment_id;
        this.client=client;
        this.status="Pending";
    }
    
    @Override
    public boolean processPayment(double amount){
        if(amount<0){
            status="Failed";
            System.out.println("Client payment is falied");
            return false;
        }
        this.amount=amount;
        this.paymentDate=new Date();
        this.status="Successful";
        System.out.println("Client payment successful");
        System.out.println("payment amount: "+this.amount);
        System.out.println("Payment status: "+ this.status);
        return true;
    }
    
    public int getPaymentId(){
        return payment_Id;
    }
    public double getAmount(){return amount;}
    public Date getPaymentDate(){return paymentDate;}
    public String getStatus(){return status;}
}
