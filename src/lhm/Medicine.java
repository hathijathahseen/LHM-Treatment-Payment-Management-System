/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;


public class Medicine extends TreatmentType{
    private String medicineCategory;
    
    public Medicine(int item_Id, String item_Name, double unit_Cost,String medicineCategory, PaymentMechanism paymentMechanism) {
        super(item_Id, item_Name, unit_Cost, paymentMechanism);
        this.medicineCategory=medicineCategory;
    }
    public double calculateItemCost(){
        return getUnitCost();}
    public String getMedicineCategory(){return medicineCategory;}
}
