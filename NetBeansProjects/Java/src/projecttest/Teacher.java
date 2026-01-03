/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class Teacher extends Person {
    private int salary;
    public Teacher(int salary, String name, int age, String address) {
        super(name, age, address);
        setSalary(salary);
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        if(salary > 0){
             this.salary = salary;
        }
    }
    @Override
    public void display(){
        super.display();
        System.out.print("Salary: "+ salary);
    }
}
