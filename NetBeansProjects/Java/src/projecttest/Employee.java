/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;


/**
 *
 * @author Admin
 */
public class Employee implements IEmployee{
    private String name;
    private int paymentPerHour;

    public Employee(String name, int paymentPerHour) {
        setName(name);
        setPaymentPerHour(paymentPerHour);
    }

    public void setName(String name) {
        if(!name.equals(""))
            this.name = name;
    }
    
    public int getPaymentPerHour() {
        return paymentPerHour;
    }

    public void setPaymentPerHour(int paymentPerHour) {
        if(paymentPerHour > 0)
            this.paymentPerHour = paymentPerHour;
    }
    
    
    @Override
    public int calculateSalary() {
        return 26*paymentPerHour;
    }

    @Override
    public String getName() {
        return name;
    }
}
