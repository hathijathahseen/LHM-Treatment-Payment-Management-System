/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lhm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
        System.out.println("====LHM Treatment Payment Management System====");
        Client client=new Client(1,"Tomies","0502832783");
        
        Operation operation=new Operation(1,"Dental Operation",200.0,"Dental",null);
        Medicine medicine=new Medicine(2,"Medicine",100.0,"General",null);
        Consultation consultation=new Consultation(3,"Basic health check up",150.0,"General",null);
        
        List<TreatmentType> applicableTypes=new ArrayList<>(Arrays.asList(medicine));
        
        InsuranceProvider provider1=new InsuranceProvider(1,"Provider A","0506781234");
        List<PolicySurcharge> surcharges=new ArrayList<>();

        InsurancePolicy policy=new InsurancePolicy(10,"POL-1010",1000.0,"Active",surcharges,provider1);
        PolicySurcharge surcharge=new PolicySurcharge(1,0.05,"Medicine surcharge", applicableTypes,policy);
        surcharges.add(surcharge);
        
        InsuranceProvider provider=new InsuranceProvider(20,"Health Insurance Company","0501234567");
        Map<Integer, InsurancePolicy> policies=new HashMap<>();
        policies.put(10,policy);
        Map<Integer, InsuranceProvider> providers=new HashMap<>();
        providers.put(10,provider1);
        
        Client_Payment clientPayment= new Client_Payment(501,client);
        Insurance_Payment insurancePayment= new Insurance_Payment(502,client, policy,provider1);
        
        TreatmentCourseItem item1=new TreatmentCourseItem(101,1,200.0,operation);
        TreatmentCourseItem item2=new TreatmentCourseItem(102,1,100.0,medicine);
        TreatmentCourseItem item3=new TreatmentCourseItem(103,2,150.0,consultation);
        
        List<TreatmentCourseItem>items1= new ArrayList<>(Arrays.asList(item1,item2));
        List<TreatmentCourseItem>items2= new ArrayList<>(Arrays.asList(item2,item3));
        
        TreatmentCourse course1=new TreatmentCourse(101,250.0,"Pending",items1,client);
        TreatmentCourse course2=new TreatmentCourse(102,100.0,"Pending",items2,client);
        
        Map<Integer, TreatmentCourse> courses=new HashMap<>();
        courses.put(101,course1);
        courses.put(102, course2);
        
        TreatmentCostCalculator calculator=new TreatmentCostCalculator();
        TreatmentPaymentSystem paymentSystem=new TreatmentPaymentSystem(calculator,courses,policies,
                providers);
        
        client.setPaymentSystem(paymentSystem);

        System.out.println("Available treatmnet courses: ");
        System.out.println("101-Id Treatment Course");
        System.out.println("102-Id Treatment Course");
        System.out.print("Enter your courseId to process treatment payment: ");
        int courseId=input.nextInt();
        
        TreatmentCourse selectedCourse=courses.get(courseId);
        if(selectedCourse==null){
            System.out.println("Invalid treatment course");
            return;
        }
        double baseCost=calculator.calculateBaseCost(selectedCourse);
        selectedCourse.updateFinalCost(baseCost);
        paymentSystem.displayFinalTreatmentCost(baseCost);
        if(!client.confirmTreatmentCost(baseCost)){
            System.out.println("Payment Cancelled");
            return;
        }
        
        System.out.println();
        System.out.println("select payment method");
        System.out.println("1. Client Payment");
        System.out.println("2. Insurance Payment");
        System.out.print("Enter your choice: ");
        int choice=input.nextInt();
        if(choice==1){
            System.out.println("--Client Payment--");
            client.selectPaymentMethod(clientPayment);
            client.processTreatmentPayment(courseId);
        }else if(choice==2){
            System.out.println("--Insurance Payment--");
            client.selectPaymentMethod(insurancePayment);
            paymentSystem.selectAlternativePayment(clientPayment);
            System.out.println("Enter your insurance policy Id: ");
            int policyId=input.nextInt();
            
            client.providePolicyDetails(policyId);
            client.processTreatmentPayment(courseId);}
        else{
            System.out.println("Invalid payment");
        }
                 
    }
    
}
