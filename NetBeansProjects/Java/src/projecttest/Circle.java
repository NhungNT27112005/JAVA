/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class Circle implements IShape {
    private double radus;

    public Circle(double radus) {
        if(radus > 0)
            this.radus = radus;
    }
    

    @Override
    public double getArea() {
        return 3.14*radus*radus;
    }

    @Override
    public double getPerimeter() {
        return 3*radus;
    }
    
}
