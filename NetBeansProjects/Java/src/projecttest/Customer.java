/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class Customer extends Person{
    private int balance;

    public Customer(int balance, String name, String address){
        super(name, address);
        setBalance(balance);
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        if(balance >0)
            this.balance = balance;
    }

    @Override
    public void display() {
        System.out.println("Customer name: "+ getName()
                + "\n"
                + "Customer address: "+ getAddress() +"\n"
                + "Balance: "+ balance
        );
    }
    
    
}
