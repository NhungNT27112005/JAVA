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
public class Rectangle implements IShape{
    private double length;
    private double width;
    public Rectangle(double length, double width) {
        if(length > 0){
            this.length = length;
        }
        if(width > 0){
            this.width = width;
        }
    }

    @Override
    public double getArea() {
        return length*width;
    }

    @Override
    public double getPerimeter() {
        return 2*(length + width);
    }

  
}


