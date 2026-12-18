/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TreatmentPaymentSystem {
    private final Map<Integer, TreatmentCourse> courses;
    private final Map<Integer, InsurancePolicy> policies;
    private final Map<Integer, InsuranceProvider> providersByPolicy;
    private final Map<Integer, PaymentMechanism> recordedPaymentMethods= new HashMap<>();
    private PaymentMechanism selectedPaymentMethod;
    
    private final TreatmentCostCalculator calculator;
    private int selectedPolicyId=-1;
    
    public TreatmentPaymentSystem(TreatmentCostCalculator calculator, Map<Integer, TreatmentCourse> existingCourses,
            Map<Integer,InsurancePolicy>existingPolicies,Map<Integer,InsuranceProvider>existingProvidersByPolicy){
        this.calculator=calculator;
        this.courses=new HashMap<>(existingCourses);
        this.policies=new HashMap<>(existingPolicies);
        this.providersByPolicy=new HashMap<>(existingProvidersByPolicy);
    }
    public void selectAlternativePayment(PaymentMechanism method){
        if(method==null){
            System.out.println("Please select a valid payment method");
            return;
        }
        selectedPaymentMethod=method;
    }
    public void providePolicyDetails(int policy_Id){
     selectedPolicyId=policy_Id;   
    }
    public boolean processTreatmentPayment(int course_Id){
        TreatmentCourse course=courses.get(course_Id);
        if(course==null){
            displayPaymentFailureMessage();
            return false;
        }
        List<TreatmentCourseItem> items=retrieveTreatmentItems(course_Id);
        if(items.isEmpty()){
            displayPaymentFailureMessage();
            return false;
        }
        PaymentMechanism method=course.getClient().getSelectedPaymentMethod();
        if(method==null){
            method=selectedPaymentMethod;
        }
        if(method==null){
            displayPaymentFailureMessage();
            return false;
        }
        double baseCost=calculator.calculateBaseCost(course);
        course.updateFinalCost(baseCost);
        double paymentAmount=baseCost;
        if(method instanceof Insurance_Payment){
            InsurancePolicy policy=policies.get(selectedPolicyId);
            if(policy==null){
                displayInvalidPolicyMessage();
                requestAlternativePaymentMethod();
                
                if(selectedPaymentMethod!=null){
                    boolean alternativeSuccessful=processThroughBridge(items,selectedPaymentMethod,baseCost);
                    if(alternativeSuccessful){
                        recordPaymentDetails(course_Id,selectedPaymentMethod);
                        course.setStatus("Successful");
                        displayPaymentConfirmation();
                        selectedPaymentMethod=null;
                        return true;
                    }
                }
                course.setStatus("Failed");
                displayPaymentFailureMessage();
                return false;
            }
            boolean valid=true;
            for(TreatmentCourseItem item:items){
                if(!policy.validatePolicy(item.getTreatmentType(),item.calculateSubtotal())){
                    valid=false;
                    break;
                }
            }
            if(!valid){
                displayInvalidPolicyMessage();
                requestAlternativePaymentMethod();
                if(selectedPaymentMethod!=null){
                    boolean alternativeSuccessful=processThroughBridge(items,selectedPaymentMethod,baseCost);
                    if(alternativeSuccessful){
                        recordPaymentDetails(course_Id,selectedPaymentMethod);
                        course.setStatus("Successful");
                        displayPaymentConfirmation();
                        selectedPaymentMethod=null;
                        return true;
                    }
                }
                course.setStatus("Failed");
                displayPaymentFailureMessage();
                return false;
            }
            paymentAmount=calculator.calculateInsuranceCost(course,policy);
            displayFinalInsuranceCost(paymentAmount,0.0);
            
            if(!course.getClient().confirmTreatmentCost(paymentAmount)){
                displayPaymentFailureMessage();
                return false;
            }   
            }
        boolean successful=processThroughBridge(items,method,paymentAmount);
        if(successful){
            recordPaymentDetails(course_Id,method);
            course.setStatus("Successful");
            displayPaymentConfirmation();
            selectedPaymentMethod=null;
        }else{
            course.setStatus("Failed");
            displayPaymentFailureMessage();
        }
        return successful;
    }
    
    private boolean processThroughBridge(List<TreatmentCourseItem> items,PaymentMechanism method,
            double amount){
        if(items==null|| items.isEmpty()||method==null){
            return false;
        }
        for(TreatmentCourseItem item:items){
            item.getTreatmentType().setPaymentMechanism(method);
        }
        return items.get(0).getTreatmentType().processPayment(amount);
    }
    public List<TreatmentCourseItem> retrieveTreatmentItems(int course_Id){
        TreatmentCourse course=courses.get(course_Id);
        if(course==null){
            return new ArrayList<>();
        }
        return course.getTreatmentDetails();
    }
    public void requestAlternativePaymentMethod(){
                System.out.println("A alternative payment method is selected");
                System.out.println("Client payment is being used as default the alternative payment");
           }
    public void recordPaymentDetails(int course_Id, PaymentMechanism paymentMethod){
        if(paymentMethod==null){
            displayPaymentFailureMessage();
            return;
        }
        recordedPaymentMethods.put(course_Id, paymentMethod);
        System.out.println("Payment details recorded for course " + course_Id + " using "+
                paymentMethod.getClass().getSimpleName());}
    public PaymentMechanism getRecordedPaymentMethod(int course_Id){
        return recordedPaymentMethods.get(course_Id);}
    public void displayFinalTreatmentCost(double baseCost){
                System.out.println("Final treatment cost: "+ baseCost);
    }
    public void displayFinalInsuranceCost(double insurnaceCost, double clientPayableAmount){
        System.out.println("Final insurance cost: "+ insurnaceCost +
        " ,Client payable amount: "+ clientPayableAmount);        
    }
    public void displayInvalidPolicyMessage(){
        System.out.println("The insurance policy is invalid");
    }
    public void displayPaymentConfirmation(){
        System.out.println("Payment successful");
    }
    public void displayPaymentFailureMessage(){
        System.out.println("Payment Failed and please try again");}
}
