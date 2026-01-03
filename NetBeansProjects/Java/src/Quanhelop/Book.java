/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanhelop;

/**
 *
 * @author Admin
 */
public class Book {
    private String name;
    private Author[] authors;
    private double price;

    public Book(String name, Author[] authors, double price) {
        setName(name);
        setPrice(price);
        if(!authors.equals("")){
            this.authors = authors;
        }       
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(!name.equals(""))
            this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if(price > 0)
            this.price = price;
    }
    public String getAuthorNames(){
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<this.authors.length;i++){
            sb.append(this.authors[i].getName());
            if(i< this.authors.length -1){
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
