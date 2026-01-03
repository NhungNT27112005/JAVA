/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanhelop;

/**
 *
 * @author Admin
 */
public class Customer {
    private int id;
    private String name;
    private int discount;

    public Customer(int id, String name, int discount) {
        if(id > 0){
            this.id = id;
        }
        setName(name);
        setDiscount(discount);
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(!name.equals(""))
            this.name = name;
    }
    public int getDiscount() {
        return discount;
    }
    public void setDiscount(int discount) {
        if(discount > 0)
            this.discount = discount;
    } 
}
