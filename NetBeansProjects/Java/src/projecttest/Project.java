/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
       int salary = sc.nextInt();
       sc.nextLine();
       String name = sc.nextLine();
       String address = sc.nextLine();
       Person p = new Employee(salary, name , address);
       p.display();
       
       int balance = sc.nextInt();
        sc.nextLine();
       String name1 = sc.nextLine();
       String address1= sc.nextLine();
       p = new Customer(balance, name1, address1);
       p.display();
    }
}
