/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

public class Operation extends TreatmentType{
    private String operationCategory;
    
    public Operation(int item_Id, String item_Name, double unit_Cost,String operationCategory, PaymentMechanism paymentMechanism) {
        super(item_Id, item_Name, unit_Cost, paymentMechanism);
        this.operationCategory=operationCategory;
    }
    public double calculateItemCost(){
        return getUnitCost();
    }
    public String getOperationCategory(){return operationCategory;}
}
