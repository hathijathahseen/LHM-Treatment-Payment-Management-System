/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;


public class Consultation extends TreatmentType{   
    private String consultationCategory;
    public Consultation(int item_Id, String item_Name, double unit_Cost,String consultationCategory,PaymentMechanism paymentMechanism) {
        super(item_Id, item_Name, unit_Cost, paymentMechanism);
        this.consultationCategory=consultationCategory;
    }
    public double calculateItemCost(){
        return getUnitCost();}
    public String getConsultationCategory(){return consultationCategory;}
}