/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanhelop;

/**
 *
 * @author Admin
 */
public class Invoice {
    private int id;
    private Customer customer;
    private double amount;
    public Invoice(int id, Customer customer, double amount) {
        if(id > 0){
            this.id = id;
        }
        setCustomer(customer);
        setAmount(amount);
    } 
    public int getId() {
        return id;
    }
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }  
    public String getCustomerName(){
        return customer.getName();
    }
    public double getAmountAftersDiscount(){
        double discountRate = this.customer.getDiscount()/100.0;
        double sotiengiam = amount * discountRate;
        double sotiencuoi = amount - sotiengiam;
        return sotiencuoi;
    }
    
}
