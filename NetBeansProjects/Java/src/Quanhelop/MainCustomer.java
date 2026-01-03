/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanhelop;

/**
 *
 * @author Admin
 */
public class MainCustomer {
    public static void main(String[] args) {
        Customer customer = new Customer(6,"Nhung",50);
        Invoice hoadon = new Invoice(6, customer, 100);
        System.out.println("Tổng tiền: " + hoadon.getAmountAftersDiscount());
    }
}
