/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class PartTimeEmployee extends Employee {
    private int workingHour;
    
    public PartTimeEmployee(int workingHour, String name, int paymentPerHour) {
        super(name, paymentPerHour);
        if(workingHour > 0){
            this.workingHour = workingHour;
        } 
    }
    
    public int calcularSalary(){
        return getPaymentPerHour() * workingHour;
    }
    
}
