/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public class Manager extends Employee{
    private int bonus;

    public Manager(int bonus, String name, int salary) {
        super(name, salary);
        setBonus(bonus);
    }
    
    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        if(bonus > 0)
        this.bonus = bonus;
    }
    @Override 
    public void display(){
        super.display();
        System.out.println("Bonus: "+ bonus);
    }
}
