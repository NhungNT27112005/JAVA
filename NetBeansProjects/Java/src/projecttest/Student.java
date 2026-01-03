/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class Student extends Person{
    private double gpa;
    public Student(double gpa, String name, int age, String address) {
        super(name, age, address);
         setGpa(gpa);
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if(gpa >=0 && gpa <=4){
             this.gpa = gpa;
        }
    }
    // Phuong thuc ghi de, sd lai ham display 
    @Override 
    public void display(){
        super.display();
        System.out.print("GPA: "+ gpa);
    }
}