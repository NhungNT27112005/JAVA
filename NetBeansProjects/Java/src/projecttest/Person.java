/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

/**
 *
 * @author Admin
 */
public abstract class Person {
    private String name;
    private String address;

    public Person(String name, String address) {
        setName(name);
        setAddress(address);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(!name.equals("")){
            this.name = name;
        }
    }
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if(!address.equals("")){
            this.address = address;
            
        }        
    }
    
    public abstract void display(); // không cài đặt cụ thể, chỉ cài đặt phương thức mẫu 
}
