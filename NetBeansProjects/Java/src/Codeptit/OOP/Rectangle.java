/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Rectangle {
    private double length, width;
/*
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
*/
    public void setInformation(){
        Scanner sc = new Scanner(System.in);
        length = sc.nextDouble();
        width = sc.nextDouble();
        
    }
    public void display(){
        System.out.println(length);
        System.out.println(width);
    }
    public double getArea(){
        return length * width;
    }
    public double getPerimeter(){
        return 2*(length + width);
    } 
    
    public static void main(String[] args) {
        Rectangle s = new Rectangle();
        s.setInformation();
        s.getArea();
        
        s.getPerimeter();
    }
}
