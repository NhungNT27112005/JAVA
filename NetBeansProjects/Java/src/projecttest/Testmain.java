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
public class Testmain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IShape i = new Rectangle(sc.nextDouble(), sc.nextDouble());
        System.out.println("Dien tich: " + i.getArea());
        System.out.println("Chu vi: "+ i.getPerimeter());
        
        i= new Circle(sc.nextDouble());  // tinh chat da hinh
        System.out.println("Area: " + i.getArea());
        System.out.println("Chu vi: ");
    }
}
