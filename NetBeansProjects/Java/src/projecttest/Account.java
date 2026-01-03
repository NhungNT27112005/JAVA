/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class Account {
     private static int id=1;
     private String accountId ;
     private String name;
     private int balance =0;
     private String cccd;
    
    public Account(String name, int balance, String cccd){
       this.accountId = String.format("%d", id++);
       setName(name);
       setBalance(balance);
       setCccd(cccd);
    }

    public String getAccountId() {
        return accountId;
    }

    public String getName() {
        return name;
    }
    
    public int getBalance() {
        return balance;
    }

    public void setName(String name) {
        if(!name.equals("")){
            this.name = name;
        }
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
    
    public String getCccd(){
        return cccd;
    }
        
    public void setCccd(String cccd) {
        if(cccd != null ){
            this.cccd = cccd;
        }
    }
    
    public void deposit(int amount){
        if(amount > 0 ){
            balance += amount;
        }
        else{
            System.out.println("Invalid!");
        }       
    }
    
    public void withdraw(int amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("Withdrawal successful: -"+amount);
        }
        else{
            System.out.println("Withdrawal failed!");
        }
    }
    
    public void display(){
        System.out.println("Account name: "+ name);
        System.out.println("Account number: "+ id);
        System.out.println("CCCD: "+ cccd);
        System.out.println("Balance: "+ balance);
    }
    
}
